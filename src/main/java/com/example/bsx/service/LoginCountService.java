package com.example.bsx.service;

import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.ApplicationScope;

@Service
@ApplicationScope
public class LoginCountService {
    private Integer loginCount = 0;

    public void increment() {
        loginCount++;
    }

    public Integer getCount() {
        return loginCount;
    }
}
