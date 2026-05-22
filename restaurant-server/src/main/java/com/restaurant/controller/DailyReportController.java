package com.restaurant.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.Result;
import com.restaurant.entity.DailyReport;
import com.restaurant.service.DailyReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/report/daily")
public class DailyReportController {

    @Autowired
    private DailyReportService dailyReportService;

    @GetMapping("/page")
    public Result<Page<DailyReport>> page(@RequestParam(defaultValue = "1") Integer current,
                                           @RequestParam(defaultValue = "10") Integer size,
                                           @RequestParam(required = false) String startDate,
                                           @RequestParam(required = false) String endDate) {
        Page<DailyReport> page = new Page<>(current, size);
        LambdaQueryWrapper<DailyReport> wrapper = new LambdaQueryWrapper<>();
        wrapper.ge(startDate != null, DailyReport::getReportDate, startDate)
               .le(endDate != null, DailyReport::getReportDate, endDate)
               .orderByDesc(DailyReport::getReportDate);
        return Result.success(dailyReportService.page(page, wrapper));
    }

    @GetMapping("/{id}")
    public Result<DailyReport> getById(@PathVariable Long id) {
        return Result.success(dailyReportService.getById(id));
    }

    @PostMapping
    public Result<?> save(@RequestBody DailyReport dailyReport) {
        dailyReportService.save(dailyReport);
        return Result.success();
    }
}
