package com.restaurant.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.MenuCategory;
import com.restaurant.mapper.MenuCategoryMapper;
import com.restaurant.service.MenuCategoryService;
import org.springframework.stereotype.Service;

@Service
public class MenuCategoryServiceImpl extends ServiceImpl<MenuCategoryMapper, MenuCategory> implements MenuCategoryService {
}
