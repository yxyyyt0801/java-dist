package com.sciatta.java.dist.core.mvc.exception;

import com.sciatta.java.dist.api.ApiException;
import com.sciatta.java.dist.api.ApiResponse;
import com.sciatta.java.dist.api.enums.StatusCode;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Created by Rain on 2026/12/12<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * GlobalExceptionHandler
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    private static final String VALIDATION_FAILED = "参数校验失败";
    private static final String MESSAGE_NOT_READABLE = "请求体格式错误";
    private static final String MISSING_REQUEST_PARAMETER = "缺少请求参数";

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<Map<String, String>> handleMethodArgumentNotValid(MethodArgumentNotValidException exception) {
        return doHandleBindException(exception);
    }

    @ExceptionHandler(BindException.class)
    public ApiResponse<Map<String, String>> handleBindException(BindException exception) {
        return doHandleBindException(exception);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ApiResponse<Map<String, String>> handleConstraintViolation(ConstraintViolationException exception) {
        Map<String, String> errors = new LinkedHashMap<>();
        exception.getConstraintViolations().forEach(violation ->
                errors.putIfAbsent(violation.getPropertyPath().toString(), violation.getMessage()));
        log.error(VALIDATION_FAILED, exception);
        return ApiResponse.fail(errors, StatusCode.VIOLATION_EXCEPTION, VALIDATION_FAILED);
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ApiResponse<Map<String, String>> handleHandlerMethodValidation(HandlerMethodValidationException exception) {
        Map<String, String> errors = new LinkedHashMap<>();
        exception.getParameterValidationResults().forEach(result -> {
            String parameterName = result.getMethodParameter().getParameterName();
            String field = parameterName == null ? "parameter" : parameterName;
            result.getResolvableErrors().forEach(error ->
                    errors.putIfAbsent(field, error.getDefaultMessage()));
        });
        exception.getCrossParameterValidationResults().forEach(error ->
                errors.putIfAbsent("parameter", error.getDefaultMessage()));

        log.error(VALIDATION_FAILED, exception);
        return ApiResponse.fail(errors, StatusCode.VIOLATION_EXCEPTION, VALIDATION_FAILED);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ApiResponse<Map<String, String>> handleHttpMessageNotReadable(HttpMessageNotReadableException exception) {
        Map<String, String> errors = new LinkedHashMap<>();
        errors.put("body", "请求体无法解析，请检查 JSON 格式及字段类型");

        log.error(MESSAGE_NOT_READABLE, exception);
        return ApiResponse.fail(errors, StatusCode.VIOLATION_EXCEPTION, MESSAGE_NOT_READABLE);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ApiResponse<Map<String, String>> handleMissingServletRequestParameter(MissingServletRequestParameterException exception) {
        Map<String, String> errors = new LinkedHashMap<>();
        errors.put(exception.getParameterName(), "缺少请求参数，期望类型：" + exception.getParameterType());

        log.error(MISSING_REQUEST_PARAMETER, exception);
        return ApiResponse.fail(errors, StatusCode.VIOLATION_EXCEPTION, MISSING_REQUEST_PARAMETER);
    }

    @ExceptionHandler(ApiException.class)
    public ApiResponse<Map<String, String>> handleApiException(ApiException exception) {
        log.error(exception.getMessage(), exception);
        return ApiResponse.of(null, exception.getStatusCode());
    }

    @ExceptionHandler(Exception.class)
    public ApiResponse<Map<String, String>> handleException(Exception exception) {
        log.error(exception.getMessage(), exception);
        return ApiResponse.fail(null);
    }

    // private

    private ApiResponse<Map<String, String>> doHandleBindException(BindException exception) {
        Map<String, String> errors = exception.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        FieldError::getDefaultMessage,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new));
        log.error(VALIDATION_FAILED, exception);
        return ApiResponse.fail(errors, StatusCode.VIOLATION_EXCEPTION, VALIDATION_FAILED);
    }
}
