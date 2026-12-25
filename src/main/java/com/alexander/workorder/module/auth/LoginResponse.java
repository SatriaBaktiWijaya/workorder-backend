package com.alexander.workorder.module.auth;

public record LoginResponse(boolean authenticated, String username, String fullName, String role, String message) {
}
