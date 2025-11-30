// com/fatezeus/data/po/ScenePO.java
package com.fatezeus.data.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fatezeus.common.entity.BaseEntity;
import lombok.Data;

@Data
@TableName("t_scene")
public class ScenePO extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name; // 场景名称 [cite: 456]
    private Long enemyId; // 主要测试敌人ID [cite: 457]
    private Integer simDuration; // 模拟时长 (秒) [cite: 458]
    private String description; // 场景描述 [cite: 459]

    // 省略 Getter/Setter...
}