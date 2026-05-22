package com.restaurant.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.MenuItem;
import com.restaurant.mapper.MenuItemMapper;
import com.restaurant.service.MenuItemService;
import org.springframework.stereotype.Service;

@Service
public class MenuItemServiceImpl extends ServiceImpl<MenuItemMapper, MenuItem> implements MenuItemService {
}
