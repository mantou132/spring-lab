package dev.mantou.spring_lab.dto.response;

public record ApiError(int status, String code, String message) {}
