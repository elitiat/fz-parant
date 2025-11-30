package com.fatezeus.core.model;

// com/fatezeus/core/model/BuffModel.java


import com.fatezeus.data.po.BuffPO;
import lombok.Data;

/**
 * Buff 状态 (运行时)
 */
@Data
public class BuffModel {
    private BuffPO baseBuff; // Buff 基础配置
    private double durationRemaining; // 剩余持续时间
    private Long targetId; // 作用目标ID (干员或敌人)

    // 省略 Getter/Setter...
}