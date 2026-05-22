package com.restaurant.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_reconciliation")
public class Reconciliation {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String period;
    private BigDecimal totalRevenue;
    private BigDecimal totalCost;
    private BigDecimal totalExpense;
    private BigDecimal netProfit;
    private Integer status;
    private Long operatorId;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
