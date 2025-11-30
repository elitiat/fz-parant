package com.fatezeus.core.model;

// com/fatezeus/core/model/OperatorModel.java


import com.fatezeus.data.po.OperatorPO;
import lombok.Data;

/**
 * 战斗中的干员模型 (动态状态)
 */

@Data
public class OperatorModel {
    private OperatorPO baseStats; // 干员基础属性 [cite: 150]
    private SkillModel currentSkillState; // 当前技能状态

    private double currentAttack; // 实时攻击力 (包含Buff)
    private double attackInterval; // 实时攻击间隔 (包含Buff)
    private int currentAttackType; // 实时攻击类型 (普攻/技能)
    private double currentSkillMultiplier = 1.0; // 实时攻击倍率

    private double nextAttackTime = 0.0; // 下次攻击时间
    private double totalDamage = 0.0; // 累计总伤害 [cite: 157]

    // 实际项目中，这里需要一个方法来实时计算当前属性（currentAttack, attackInterval等）
    // ...

    // 省略 Getter/Setter...
}