package org.lilyana.controller;

import lombok.RequiredArgsConstructor;
import org.lilyana.common.convention.result.Result;
import org.lilyana.common.convention.result.Results;
import org.lilyana.dto.resp.UserRespDTO;
import org.lilyana.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 根据用户名查询用户信息
     */
    @GetMapping("/api/snaplink/admin/v1/user/{username}")
    public Result<UserRespDTO> getUserByUsername(@PathVariable("username") String username) {
        return Results.success(userService.getUserByUsername(username));
    }
}
