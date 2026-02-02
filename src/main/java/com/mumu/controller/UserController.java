package com.mumu.controller;

import com.mumu.dao.UserDao;
import com.mumu.pojo.Result;
import com.mumu.pojo.User;
import com.mumu.service.UserService;
import com.mumu.utils.JwtUtil;
import com.mumu.utils.Md5Util;
import com.mumu.utils.ThreadLocalUtil;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.URL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.print.attribute.standard.RequestingUserName;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
@Validated
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/register")
    public Result register(@Pattern(regexp = "^\\S{5,16}$")String username,@Pattern(regexp = "^\\S{5,16}$") String password, @Pattern(regexp = "^\\S{5,16}$") String repassword) {
        if (!repassword.equals(password)) {
            return Result.error("两次密码不一致");
        }
        User u = userService.getByUserName(username);
        if (u == null) {
            // 此时该用户名未被占用
            userService.register(username, password);
            return Result.success("注册成功");
        } else {
            // 此时用户名已被占用
            return Result.error("该用户名已存在");
        }
    }

    @RequestMapping("/login")
    public Result login(@Pattern(regexp = "^\\S{5,16}$")String username,@Pattern(regexp = "^\\S{5,16}$") String password) {
        User loginUser = userService.getByUserName(username);
        if (loginUser == null) {
            return Result.error("用户名错误");
        }
        if (loginUser.getPassword().equals(Md5Util.getMD5String(password))) {
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", loginUser.getId());
            claims.put("username", loginUser.getUsername());
            String token = JwtUtil.genToken(claims);
            return Result.success(token);
        } else {
            return Result.error("密码错误");
        }
    }

    @GetMapping("/userinfo")
    public Result userInfo() {
        Map<String, Object> claims = ThreadLocalUtil.get();
        String username = (String) claims.get("username");
        User user = userService.getByUserName(username);
        return Result.success(user);
    }

    @PutMapping("/update")
    public Result update(@RequestBody @Validated User user) {
        userService.update(user);
        return Result.success("更新成功");
    }

    @PatchMapping("/update/avatar")
    public Result updateAvatar(@RequestParam @URL String avatarUrl) {
        System.out.println(avatarUrl);
        userService.updateAvatar(avatarUrl);
        return Result.success("更新成功");
    }

    @PatchMapping("/updatePwd")
    public Result updatePwd(@RequestBody Map<String, String> params) {
        String oldPwd = params.get("old_pwd");
        String newPwd = params.get("new_pwd");
        String rePwd = params.get("re_pwd");

        if (!StringUtils.hasLength(oldPwd) ||
                !StringUtils.hasLength(newPwd) ||
                !StringUtils.hasLength(rePwd)) {
            return Result.error("缺少必要的参数");
        }

        Map<String, Object> map = ThreadLocalUtil.get();
        String username = (String) map.get("username");
        User user = userService.getByUserName(username);
        if (!user.getPassword().equals(Md5Util.getMD5String(oldPwd))) {
            return Result.error("原密码错误");
        }

        if (!newPwd.equals(rePwd)) {
            return Result.error("两次新密码不一致");
        }

        if (!newPwd.matches("^\\S{5,16}$")) {
            return Result.error("新密码格式错误，需5-16位非空白字符");
        }

        userService.updatePwd(newPwd);

        return Result.success("密码修改成功");
    }
}
