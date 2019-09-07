package com.crud.tasks.config;

import lombok.Getter;
import org.springframework.stereotype.Component;

@Component
@Getter
public class AdminConfig {
    @org.springframework.beans.factory.annotation.Value("${admin.mail}")
    private String adminMail;
}
