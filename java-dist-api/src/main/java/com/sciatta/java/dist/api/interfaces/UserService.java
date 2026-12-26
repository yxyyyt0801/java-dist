package com.sciatta.java.dist.api.interfaces;

import com.sciatta.java.dist.api.ApiException;
import com.sciatta.java.dist.api.ApiRequest;
import com.sciatta.java.dist.api.ApiResponse;
import com.sciatta.java.dist.api.model.User;
import jakarta.validation.Valid;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Created by Rain on 2026/12/11<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * UserService
 */
@RequestMapping("/api/user")
@FeignClient(value = "${user-service.name}")
@DubboService
public interface UserService {

    @PostMapping("/register/v1")
    @Deprecated
    ApiResponse<Boolean> registerUser(@RequestBody @Valid ApiRequest<User> user) throws ApiException;   // @Valid 级联验证，接口声明后，实现类不需再声明

    @PostMapping("/register/v2")
    Boolean registerUser(@RequestBody @Valid User user) throws ApiException;

    @GetMapping("/get")
    User getUser(@RequestParam("id") Long id) throws ApiException;

}
