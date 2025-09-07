// package com.Reigns_Technologies.New_sacco_savings_app;

// import org.springframework.boot.CommandLineRunner;
// import org.springframework.boot.SpringApplication;
// import org.springframework.boot.autoconfigure.SpringBootApplication;
// import org.springframework.context.ApplicationContext;
// import org.springframework.context.annotation.Bean;

// @SpringBootApplication
// public class NewSaccoSavingsAppApplication {

//     public static void main(String[] args) {
//         SpringApplication.run(NewSaccoSavingsAppApplication.class, args);
//     }

//     // ✅ This method is outside main(), inside the class
//     @Bean
//     CommandLineRunner showBeans(ApplicationContext ctx) {
//         return args -> {
//             System.out.println("=== Beans containing 'member' ===");
//             for (String bean : ctx.getBeanDefinitionNames()) {
//                 if (bean.toLowerCase().contains("member")) {
//                     System.out.println(bean);
//                 }
//             }
//         };
//     }
// }
