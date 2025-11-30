// com/fatezeus/data/po/BuffPO.java
package com.fatezeus.data.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fatezeus.common.entity.BaseEntity;
import lombok.Data;

@TableName("t_buff")
@Data
public class BuffPO extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name; // Buff名称 [cite: 442]
    private String type; // 类型 (ATK_PCT/ATK_FLAT/ASPD/DEF_RED) [cite: 443]
    private Double value; // 数值 [cite: 444]
    private Boolean isDebuff; // 是否为对敌Debuff (0:否 1:是) [cite: 445]
    private Double duration; // 持续时间 (NULL表示永久) [cite: 446]
    private String description;

    // 省略 Getter/Setter...

}