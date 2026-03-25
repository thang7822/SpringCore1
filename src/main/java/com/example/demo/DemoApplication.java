package com.example.demo;

import com.example.demo.config.Calculator;
import com.example.demo.service.MessageService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {

        ConfigurableApplicationContext context = SpringApplication.run(DemoApplication.class, args);

        System.out.println("\n--- BẮT ĐẦU DEMO ---\n");

        MessageService messageService = context.getBean(MessageService.class);
        messageService.doSomething();

        Calculator adder = (Calculator) context.getBean("adder");
        Calculator division = (Calculator) context.getBean("division");

        System.out.println("LOG 5: [Calculator] Phép cộng 10 + 5 = " + adder.calculate(10, 5));

        try {
            System.out.println("LOG 6: [Calculator] Phép chia 10 / 2 = " + division.calculate(10, 2));
            System.out.println("LOG 7: [Calculator] Thử chia cho 0...");
            division.calculate(10, 0);
        } catch (RuntimeException e) {
            System.out.println("Cảnh báo: " + e.getMessage());
        }

        System.out.println("\n--- KẾT THÚC DEMO, ĐÓNG APP ---");

        context.close();
    }

}
