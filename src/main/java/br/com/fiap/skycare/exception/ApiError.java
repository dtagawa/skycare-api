package br.com.fiap.skycare.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ApiError(LocalDateTime timestamp, Integer status, String error, String message, List<String> details) {}
