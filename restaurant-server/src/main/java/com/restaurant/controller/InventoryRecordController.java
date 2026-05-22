package com.restaurant.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.Result;
import com.restaurant.entity.InventoryRecord;
import com.restaurant.service.InventoryRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory/record")
public class InventoryRecordController {

    @Autowired
    private InventoryRecordService inventoryRecordService;

    @GetMapping("/page")
    public Result<Page<InventoryRecord>> page(@RequestParam(defaultValue = "1") Integer current,
                                               @RequestParam(defaultValue = "10") Integer size,
                                               @RequestParam(required = false) Long inventoryId) {
        Page<InventoryRecord> page = new Page<>(current, size);
        LambdaQueryWrapper<InventoryRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(inventoryId != null, InventoryRecord::getInventoryId, inventoryId)
               .orderByDesc(InventoryRecord::getCreateTime);
        return Result.success(inventoryRecordService.page(page, wrapper));
    }

    @PostMapping
    public Result<?> save(@RequestBody InventoryRecord record) {
        inventoryRecordService.save(record);
        return Result.success();
    }
}
