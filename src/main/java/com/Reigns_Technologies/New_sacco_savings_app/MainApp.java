package com.Reigns_Technologies.New_sacco_savings_app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
public class MainApp implements CommandLineRunner{
      public static void main(String[] args) {
        SpringApplication.run(MainApp.class, args);
    }

    public void run(String... args) throws Exception{

      System.out.println("Application started.....");

    }

  
}
