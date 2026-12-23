package com.ems.dto;

public class LoginResponse {

    private String token;
    private String tokenType;
    private String email;
    private Long employeeId;
    private String role;

    public LoginResponse(String token, String email,
                         Long employeeId, String role) {
        this.token = token;
        this.tokenType = "Bearer";
        this.email = email;
        this.employeeId = employeeId;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public String getEmail() {
        return email;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getRole() {
        return role;
    }
}
