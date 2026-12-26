package com.sciatta.java.dist.core.service;

import com.sciatta.java.dist.api.ApiException;
import com.sciatta.java.dist.api.ApiRequest;
import com.sciatta.java.dist.api.ApiResponse;
import com.sciatta.java.dist.api.enums.StatusCode;
import com.sciatta.java.dist.api.interfaces.UserService;
import com.sciatta.java.dist.api.model.User;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ConcurrentHashMap;

/**
 * Created by Rain on 2026/12/26<br>
 * All Rights Reserved(C) 2017 - 2026 SCIATTA <br> <p/>
 * UserServiceImpl
 */
@RestController
public class UserServiceImpl implements UserService {

    private final ConcurrentHashMap<Long, User> userMap = new ConcurrentHashMap<>();

    @Override
    @Deprecated
    public ApiResponse<Boolean> registerUser(ApiRequest<User> user) throws ApiException {
        Boolean result = registerUser(user.getBody());
        return ApiResponse.success(result);
    }

    @Override
    public Boolean registerUser(User user) throws ApiException {
        User absent = userMap.putIfAbsent(user.getId(), user);
        if (ObjectUtils.isEmpty(absent)) {
            return true;
        }

        throw new ApiException(StatusCode.USER_EXIST);
    }

    @Override
    public User getUser(Long id) throws ApiException {
        User user = userMap.get(id);
        if (user == null) {
            throw new ApiException(StatusCode.USER_NOT_FOUND);
        }
        return user;
    }
}
