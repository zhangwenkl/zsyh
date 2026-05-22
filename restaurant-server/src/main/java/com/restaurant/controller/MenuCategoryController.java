package com.restaurant.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.Result;
import com.restaurant.entity.MenuCategory;
import com.restaurant.service.MenuCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/menu/category")
public class MenuCategoryController {

    @Autowired
    private MenuCategoryService menuCategoryService;

    @GetMapping("/page")
    public Result<Page<MenuCategory>> page(@RequestParam(defaultValue = "1") Integer current,
                                            @RequestParam(defaultValue = "10") Integer size) {
        Page<MenuCategory> page = new Page<>(current, size);
        return Result.success(menuCategoryService.page(page));
    }

    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(menuCategoryService.list(new LambdaQueryWrapper<MenuCategory>().eq(MenuCategory::getStatus, 1).orderByAsc(MenuCategory::getSortOrder)));
    }

    @GetMapping("/{id}")
    public Result<MenuCategory> getById(@PathVariable Long id) {
        return Result.success(menuCategoryService.getById(id));
    }

    @PostMapping
    public Result<?> save(@RequestBody MenuCategory menuCategory) {
        menuCategoryService.save(menuCategory);
        return Result.success();
    }

    @PutMapping
    public Result<?> update(@RequestBody MenuCategory menuCategory) {
        menuCategoryService.updateById(menuCategory);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        menuCategoryService.removeById(id);
        return Result.success();
    }
}
