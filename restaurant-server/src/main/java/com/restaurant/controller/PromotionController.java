package com.restaurant.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.Result;
import com.restaurant.entity.Promotion;
import com.restaurant.service.PromotionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/promotion")
public class PromotionController {

    @Autowired
    private PromotionService promotionService;

    @GetMapping("/page")
    public Result<Page<Promotion>> page(@RequestParam(defaultValue = "1") Integer current,
                                         @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(promotionService.page(new Page<>(current, size)));
    }

    @GetMapping("/{id}")
    public Result<Promotion> getById(@PathVariable Long id) {
        return Result.success(promotionService.getById(id));
    }

    @PostMapping
    public Result<?> save(@RequestBody Promotion promotion) {
        promotionService.save(promotion);
        return Result.success();
    }

    @PutMapping
    public Result<?> update(@RequestBody Promotion promotion) {
        promotionService.updateById(promotion);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        promotionService.removeById(id);
        return Result.success();
    }
}
