package com.fatezeus.core.model;

// com/fatezeus/core/engine/DamageCalculator.java


import com.fatezeus.core.model.EnemyModel;
import com.fatezeus.core.model.OperatorModel;
import org.springframework.stereotype.Component;

/**
 * 单次攻击伤害计算类，考虑护甲、倍率等
 */
@Component // 标记为 Spring 组件，方便 Service 层注入
public class DamageCalculator {

    /**
     * 计算单次攻击（或技能攻击）对单个敌人的实际伤害。
     * @param op 干员模型 (提供攻击力、倍率)
     * @param enemy 敌人模型 (提供防御力、法抗)
     * @return 实际伤害数值
     */
    public double calculateDamage(OperatorModel op, EnemyModel enemy) {
        // TODO: 实际的伤害计算公式 (物理、法术、真实伤害类型不同)

        double baseAttack = op.getCurrentAttack(); // 综合干员基础攻击、天赋、Buff后的攻击力
        double skillMultiplier = op.getCurrentSkillMultiplier();
        int attackType = op.getCurrentAttackType();

        double finalDamage;

        switch (attackType) {
            case 0: // 物理伤害 [cite: 392]
                finalDamage = baseAttack * skillMultiplier - enemy.getCurrentDefense();
                break;
            case 1: // 法术伤害 [cite: 392]
                double magicResReduction = 1.0 - (enemy.getCurrentMagicRes() / 100.0);
                finalDamage = baseAttack * skillMultiplier * magicResReduction;
                break;
            case 2: // 真实伤害 [cite: 392]
                finalDamage = baseAttack * skillMultiplier; // 真实伤害无视防御和法抗
                break;
            default:
                finalDamage = 0.0;
        }

        // 伤害至少为攻击力的 5% 或 1 点（通常的塔防游戏机制）
        return Math.max(1.0, finalDamage);
    }
}