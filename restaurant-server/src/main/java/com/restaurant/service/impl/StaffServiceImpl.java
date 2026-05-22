package com.restaurant.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.Staff;
import com.restaurant.mapper.StaffMapper;
import com.restaurant.service.StaffService;
import org.springframework.stereotype.Service;

@Service
public class StaffServiceImpl extends ServiceImpl<StaffMapper, Staff> implements StaffService {

    @Override
    public Staff getByUsername(String username) {
        return baseMapper.selectByUsername(username);
    }
}
