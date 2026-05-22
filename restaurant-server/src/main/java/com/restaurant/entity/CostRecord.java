package com.restaurant.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("t_cost_record")
public class CostRecord {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String category;
    private BigDecimal amount;
    private String description;
    private Long operatorId;
    private LocalDateTime costDate;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
