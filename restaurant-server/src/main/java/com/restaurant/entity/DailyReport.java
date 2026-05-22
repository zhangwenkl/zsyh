package com.restaurant.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_daily_report")
public class DailyReport {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String reportDate;
    private Integer orderCount;
    private BigDecimal totalRevenue;
    private BigDecimal totalCost;
    private BigDecimal totalExpense;
    private BigDecimal grossProfit;
    private BigDecimal netProfit;
    private Integer customerCount;
    private BigDecimal avgPerCustomer;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
