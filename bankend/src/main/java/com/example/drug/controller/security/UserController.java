package com.example.drug.controller.security;

import com.example.drug.common.core.domain.AjaxResult;
import com.example.drug.domain.security.User;
import com.example.drug.service.security.UserService;
import com.example.drug.common.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/login")
    public AjaxResult login(@RequestBody User userForm) {
        User user = userService.getUserByUsername(userForm.getUsername());
        if (user == null) {
            return AjaxResult.error("用户不存在");
        }
        if (!userForm.getPassword().equals(user.getPassword())) {
            return AjaxResult.error("密码错误");
        }

        String token = JwtUtil.createToken(user);
        user.setToken(token);
        user.setPassword(null);
        return AjaxResult.success(user);
    }

    @GetMapping("/token/isValid")
    public AjaxResult isValid(String token) {
        String tokenRtn = JwtUtil.verifyToken(token);
        String msg;
        if (tokenRtn == null) {
            msg = "token过期或无效";
        } else if (token.equals(tokenRtn)) {
            msg = "token有效，无需续时";
        } else {
            msg = "token有效，已续时";
        }
        return AjaxResult.success(msg, tokenRtn);
    }
}