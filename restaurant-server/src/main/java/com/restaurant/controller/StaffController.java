package com.restaurant.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.JwtTokenUtil;
import com.restaurant.common.Result;
import com.restaurant.entity.Staff;
import com.restaurant.service.StaffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @GetMapping("/page")
    public Result<Page<Staff>> page(@RequestParam(defaultValue = "1") Integer current,
                                     @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(staffService.page(new Page<>(current, size)));
    }

    @PostMapping
    public Result<?> save(@RequestBody Staff staff) {
        staff.setPassword(passwordEncoder.encode(staff.getPassword()));
        staffService.save(staff);
        return Result.success();
    }

    @PutMapping
    public Result<?> update(@RequestBody Staff staff) {
        if (staff.getPassword() != null && !staff.getPassword().isEmpty()) {
            staff.setPassword(passwordEncoder.encode(staff.getPassword()));
        }
        staffService.updateById(staff);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        staffService.removeById(id);
        return Result.success();
    }

    @PostMapping("/login")
    public Result<?> login(@RequestBody Map<String, String> loginForm) {
        String username = loginForm.get("username");
        String password = loginForm.get("password");
        Staff staff = staffService.getByUsername(username);
        if (staff == null || !passwordEncoder.matches(password, staff.getPassword())) {
            return Result.error(401, "用户名或密码错误");
        }
        if (staff.getStatus() != 1) {
            return Result.error(403, "账号已被禁用");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", staff.getRole());
        claims.put("name", staff.getName());
        String token = jwtTokenUtil.generateToken(username, claims);
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("staff", staff);
        return Result.success(result);
    }
}
