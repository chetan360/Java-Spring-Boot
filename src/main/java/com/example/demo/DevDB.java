package com.example.demo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name="deploy.env", havingValue = "developement")
public class DevDB implements DB {

    @Override
    public String getData() {
        return "Dev Data.";
    }
}
