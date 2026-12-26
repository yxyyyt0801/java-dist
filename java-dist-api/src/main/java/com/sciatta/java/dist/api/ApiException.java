package com.sciatta.java.dist.api;

import com.sciatta.java.dist.api.enums.StatusCode;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Rain on 2026/12/19<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ApiException
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ApiException extends RuntimeException {
    private StatusCode statusCode;

    public ApiException() {
        // 用于序列化
    }

    public ApiException(String message) {
        super(message);
    }

    public ApiException(StatusCode statusCode) {
        super(statusCode.getMessage());
        this.statusCode = statusCode;
    }

    public ApiException(String message, Throwable cause) {
        super(message, cause, false, false);    // writableStackTrace = false 不写入堆栈，减少序列化开销
    }

}
