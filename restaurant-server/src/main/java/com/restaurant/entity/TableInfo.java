package com.restaurant.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("t_table_info")
public class TableInfo {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String tableNo;
    private String area;
    private Integer seatCount;
    private Integer status;
    private Long currentOrderId;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
