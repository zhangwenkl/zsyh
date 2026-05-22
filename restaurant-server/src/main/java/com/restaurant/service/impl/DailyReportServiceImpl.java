package com.restaurant.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.DailyReport;
import com.restaurant.mapper.DailyReportMapper;
import com.restaurant.service.DailyReportService;
import org.springframework.stereotype.Service;

@Service
public class DailyReportServiceImpl extends ServiceImpl<DailyReportMapper, DailyReport> implements DailyReportService {
}
