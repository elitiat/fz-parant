package com.fatezeus.core.model;
// com/fatezeus/core/model/SkillModel.java

import lombok.Data;

/**
 * 技能状态 (运行时)
 */
@Data
public class SkillModel {
    private Long skillId;
    private double durationRemaining; // 剩余持续时间
    private double cooldownRemaining; // 剩余冷却时间
    private double currentSp = 0.0; // 当前SP (用于自回/受击回)
    private boolean isActive = false; // 是否激活

    // 省略 Getter/Setter...
}