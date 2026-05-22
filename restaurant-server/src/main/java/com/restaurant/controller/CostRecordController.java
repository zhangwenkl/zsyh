package com.restaurant.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.Result;
import com.restaurant.entity.CostRecord;
import com.restaurant.service.CostRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cost")
public class CostRecordController {

    @Autowired
    private CostRecordService costRecordService;

    @GetMapping("/page")
    public Result<Page<CostRecord>> page(@RequestParam(defaultValue = "1") Integer current,
                                          @RequestParam(defaultValue = "10") Integer size,
                                          @RequestParam(required = false) String category) {
        Page<CostRecord> page = new Page<>(current, size);
        LambdaQueryWrapper<CostRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(category != null, CostRecord::getCategory, category)
               .orderByDesc(CostRecord::getCreateTime);
        return Result.success(costRecordService.page(page, wrapper));
    }

    @PostMapping
    public Result<?> save(@RequestBody CostRecord costRecord) {
        costRecordService.save(costRecord);
        return Result.success();
    }

    @PutMapping
    public Result<?> update(@RequestBody CostRecord costRecord) {
        costRecordService.updateById(costRecord);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        costRecordService.removeById(id);
        return Result.success();
    }
}
