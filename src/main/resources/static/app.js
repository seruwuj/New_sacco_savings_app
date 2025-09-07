document.getElementById("loginBtn").addEventListener("click", function() {
  const saccoId = Number(prompt("Enter your SACCO ID:"));

  if (saccoId) {
    fetch(`http://localhost:8086/api/members/${saccoId}`)
      .then(response => {
        if (!response.ok) throw new Error("User not found");
        return response.json();
      })
      .then(member => {
        document.getElementById("welcomeMessage").textContent =
          `Welcome to Gayaza Kyetume Mixed Farmer's SACCO, ${member.name}!`;

        document.getElementById("savingsAmount").textContent = member.savingsAmount || 0;
        document.getElementById("sharesAmount").textContent = member.shares || 0;

        document.getElementById("welcomeSection").style.display = "block";
      })
      .catch(error => {
        alert("Invalid SACCO ID or member not found!");
        console.error(error);
      });
  }
});
