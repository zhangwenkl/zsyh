package com.restaurant.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.Reconciliation;
import com.restaurant.mapper.ReconciliationMapper;
import com.restaurant.service.ReconciliationService;
import org.springframework.stereotype.Service;

@Service
public class ReconciliationServiceImpl extends ServiceImpl<ReconciliationMapper, Reconciliation> implements ReconciliationService {
}
