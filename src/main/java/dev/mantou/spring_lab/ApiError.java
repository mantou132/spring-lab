package dev.mantou.spring_lab;

public record ApiError(int status, String code, String message) {}
