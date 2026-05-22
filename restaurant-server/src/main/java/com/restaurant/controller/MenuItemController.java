package com.restaurant.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.Result;
import com.restaurant.entity.MenuItem;
import com.restaurant.service.MenuItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menu/item")
public class MenuItemController {

    @Autowired
    private MenuItemService menuItemService;

    @GetMapping("/page")
    public Result<Page<MenuItem>> page(@RequestParam(defaultValue = "1") Integer current,
                                        @RequestParam(defaultValue = "10") Integer size,
                                        @RequestParam(required = false) Long categoryId,
                                        @RequestParam(required = false) String name) {
        Page<MenuItem> page = new Page<>(current, size);
        LambdaQueryWrapper<MenuItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(categoryId != null, MenuItem::getCategoryId, categoryId)
               .like(name != null, MenuItem::getName, name)
               .orderByAsc(MenuItem::getSortOrder);
        return Result.success(menuItemService.page(page, wrapper));
    }

    @GetMapping("/list")
    public Result<?> list(@RequestParam(required = false) Long categoryId) {
        LambdaQueryWrapper<MenuItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MenuItem::getStatus, 1)
               .eq(categoryId != null, MenuItem::getCategoryId, categoryId)
               .orderByAsc(MenuItem::getSortOrder);
        return Result.success(menuItemService.list(wrapper));
    }

    @GetMapping("/{id}")
    public Result<MenuItem> getById(@PathVariable Long id) {
        return Result.success(menuItemService.getById(id));
    }

    @PostMapping
    public Result<?> save(@RequestBody MenuItem menuItem) {
        menuItemService.save(menuItem);
        return Result.success();
    }

    @PutMapping
    public Result<?> update(@RequestBody MenuItem menuItem) {
        menuItemService.updateById(menuItem);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        menuItemService.removeById(id);
        return Result.success();
    }
}
