package com.restaurant.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.CostRecord;
import com.restaurant.mapper.CostRecordMapper;
import com.restaurant.service.CostRecordService;
import org.springframework.stereotype.Service;

@Service
public class CostRecordServiceImpl extends ServiceImpl<CostRecordMapper, CostRecord> implements CostRecordService {
}
