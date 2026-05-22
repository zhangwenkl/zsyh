package com.restaurant.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.TableInfo;
import com.restaurant.mapper.TableInfoMapper;
import com.restaurant.service.TableInfoService;
import org.springframework.stereotype.Service;

@Service
public class TableInfoServiceImpl extends ServiceImpl<TableInfoMapper, TableInfo> implements TableInfoService {
}
