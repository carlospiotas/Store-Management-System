package com.isep.acme.model;

import lombok.AllArgsConstructor;
import org.springframework.security.core.GrantedAuthority;

import lombok.Value;

@Value
@AllArgsConstructor

public class Role implements GrantedAuthority {

    public static final String Admin = "Admin";

    public static final String PM = "PM";

    public static final String Reviewer = "Reviewer";

    public static final String Voter = "Voter";

    public static final String user = "user";

    private String authority;
}
