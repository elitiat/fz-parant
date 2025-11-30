// com/fatezeus/data/po/OperatorPO.java
package com.fatezeus.data.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fatezeus.common.entity.BaseEntity; // 继承自 BaseEntity
import lombok.Data;

@TableName("t_operator")
@Data
public class OperatorPO extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id; // 主键ID [cite: 384]
    private String name; // 干员代号 [cite: 385]
    private Integer classType; // 职业 [cite: 386]
    private Integer rarity; // 星级 [cite: 387]
    private Integer baseAtk; // 面板攻击力 [cite: 388]
    private String description; // 描述 [cite: 394]

    // ... 省略其他属性和 Getter/Setter ...
}