package com.example.myapp.model;

import com.example.myapp.enums.UserTier;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class User {
    public String userId;
    public final UserTier tier;
}
