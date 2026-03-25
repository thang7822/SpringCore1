package com.example.demo.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MessageService {
    @Value("${app.system.name}")
    private String sysName;

    @Value("${app.messages.init}")
    private String initMsg;

    @Value("${app.messages.destroy}")
    private String destroyMsg;

    public MessageService() {
        System.out.println("LOG 1: [Constructor] Bean được tạo. sysName vẫn là: " + sysName);
    }

    @PostConstruct
    public void init() {
        System.out.println("LOG 2: [" + sysName + "] " + initMsg);
    }

    public void doSomething() {
        System.out.println("LOG 3: [Running] Service đang hoạt động...");
    }

    @PreDestroy
    public void tearDown() {
        System.out.println("LOG 4: [" + sysName + "] " + destroyMsg);
    }
}
