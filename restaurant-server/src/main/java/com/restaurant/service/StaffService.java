package com.restaurant.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.restaurant.entity.Staff;

public interface StaffService extends IService<Staff> {
    Staff getByUsername(String username);
}
