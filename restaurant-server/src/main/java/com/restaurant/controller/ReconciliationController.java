package com.restaurant.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.Result;
import com.restaurant.entity.Reconciliation;
import com.restaurant.service.ReconciliationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reconciliation")
public class ReconciliationController {

    @Autowired
    private ReconciliationService reconciliationService;

    @GetMapping("/page")
    public Result<Page<Reconciliation>> page(@RequestParam(defaultValue = "1") Integer current,
                                               @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(reconciliationService.page(new Page<>(current, size)));
    }

    @GetMapping("/{id}")
    public Result<Reconciliation> getById(@PathVariable Long id) {
        return Result.success(reconciliationService.getById(id));
    }

    @PostMapping
    public Result<?> save(@RequestBody Reconciliation reconciliation) {
        reconciliationService.save(reconciliation);
        return Result.success();
    }

    @PutMapping
    public Result<?> update(@RequestBody Reconciliation reconciliation) {
        reconciliationService.updateById(reconciliation);
        return Result.success();
    }
}
