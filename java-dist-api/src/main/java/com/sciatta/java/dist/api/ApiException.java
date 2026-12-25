package com.sciatta.java.dist.api;

/**
 * Created by Rain on 2026/12/19<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * ApiException
 */
public class ApiException extends RuntimeException {
    public ApiException() {
        // 用于序列化
    }

    public ApiException(String message, Throwable cause) {
        super(message, cause, false, false);    // writableStackTrace = false 不写入堆栈，减少序列化开销
    }

}
