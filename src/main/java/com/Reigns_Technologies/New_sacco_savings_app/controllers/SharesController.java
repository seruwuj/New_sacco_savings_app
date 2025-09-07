package com.Reigns_Technologies.New_sacco_savings_app.controllers;

import com.Reigns_Technologies.New_sacco_savings_app.models.Shares;
import com.Reigns_Technologies.New_sacco_savings_app.models.SharesRequest;
import com.Reigns_Technologies.New_sacco_savings_app.repositories.MemberRepository;
import com.Reigns_Technologies.New_sacco_savings_app.repositories.SharesRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shares")
public class SharesController {

    private final SharesRepository sharesRepository;
    private final MemberRepository memberRepository;

    public SharesController(SharesRepository sharesRepository, MemberRepository memberRepository) {
        this.sharesRepository = sharesRepository;
        this.memberRepository = memberRepository;
    }

    // ✅ Get all shares
    @GetMapping
    public List<Shares> getAllShares() {
        return sharesRepository.findAll();
    }

    // ✅ Add new shares
    @PostMapping
    public Shares addShares(@RequestBody SharesRequest request) {
        // Ensure member exists
        memberRepository.findById(request.getSaccoId())
                .orElseThrow(() -> new RuntimeException("Member not found with Sacco ID " + request.getSaccoId()));

        // Prevent duplicate shares for the same member
        if (sharesRepository.existsBySaccoId(request.getSaccoId())) {
            throw new RuntimeException("Member with sacco ID " + request.getSaccoId() + " already has shares");
        }

        // Create shares record
        Shares shares = new Shares();
        shares.setNumberOfShares(request.getNumberOfShares());
        shares.setPricePerShare(request.getPricePerShare());
        shares.setDate(request.getDate());
        shares.setSaccoId(request.getSaccoId());  

        return sharesRepository.save(shares);
    }

    // ✅ Get shares by ID
    @GetMapping("/{id}")
    public Shares getSharesById(@PathVariable Long id) {
        return sharesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Shares record not found with id " + id));
    }

    // ✅ Delete shares by ID
    @DeleteMapping("/{id}")
    public void deleteShares(@PathVariable Long id) {
        sharesRepository.deleteById(id);
    }
}
