package com.example.app.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class LoginHistory {
    int idx;
    String memberId;
    LocalDateTime loginAt;



}
