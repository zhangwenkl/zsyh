package com.restaurant.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.Result;
import com.restaurant.entity.TableInfo;
import com.restaurant.service.TableInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/table")
public class TableInfoController {

    @Autowired
    private TableInfoService tableInfoService;

    @GetMapping("/page")
    public Result<Page<TableInfo>> page(@RequestParam(defaultValue = "1") Integer current,
                                         @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(tableInfoService.page(new Page<>(current, size)));
    }

    @GetMapping("/list")
    public Result<?> list() {
        return Result.success(tableInfoService.list());
    }

    @GetMapping("/{id}")
    public Result<TableInfo> getById(@PathVariable Long id) {
        return Result.success(tableInfoService.getById(id));
    }

    @PostMapping
    public Result<?> save(@RequestBody TableInfo tableInfo) {
        tableInfoService.save(tableInfo);
        return Result.success();
    }

    @PutMapping
    public Result<?> update(@RequestBody TableInfo tableInfo) {
        tableInfoService.updateById(tableInfo);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        tableInfoService.removeById(id);
        return Result.success();
    }
}
