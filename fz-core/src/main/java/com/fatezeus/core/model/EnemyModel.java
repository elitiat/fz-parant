package com.fatezeus.core.model;

// com/fatezeus/core/model/EnemyModel.java


import com.fatezeus.data.po.EnemyPO;
import lombok.Data;

import java.util.List;

/**
 * 战斗中的敌人模型 (动态状态)
 */
@Data
public class EnemyModel {

    // --- 静态配置 ---
    private Long id;
    private String name;
    private int baseDefense;   // [cite_start]// 基础护甲 [cite: 429]
    private int baseMagicRes;   //[cite_start]// 基础法术抗性 [cite: 430]
    private int maxHp;          //[cite_start]// 最大生命值 [cite: 431]
    private int type;         //  [cite_start]// 类型 (0:普通 1:精英 2:领袖) [cite: 433]

    // --- 动态状态 ---
    private double currentHP;           // 当前生命值
    private double currentDefense;      // 实时防御力 (受Debuff影响)
    private double currentMagicRes;     // 实时法术抗性 (受Debuff影响)
    private int count;               //   [cite_start]// 数量 (用于 AOE 伤害计算，默认 1) [cite: 432]

    private List<BuffModel> activeDebuffs; // 当前生效的减益 Buff 列表

    /**
     * 构造函数：使用数据库 PO 初始化模型
     * @param po 敌人数据库实体
     */
    public EnemyModel(EnemyPO po) {
        this.id = po.getId();
        this.name = po.getName();
        this.baseDefense = po.getDefense();
        this.baseMagicRes = po.getMagicRes();
        this.maxHp = po.getHp();
        this.currentHP = po.getHp(); // 战斗开始时 HP 等于最大 HP
        this.currentDefense = po.getDefense(); // 战斗开始时实时防御等于基础防御
        this.currentMagicRes = po.getMagicRes();
        this.type = po.getType();
        this.count = po.getCount();
    }

    /**
     * 应用 Buff/Debuff 效果到敌人的实时属性上
     * 战斗模拟循环中需要调用此方法来更新实时属性。
     */
    public void applyEffects() {
        // 重置为基础属性
        this.currentDefense = this.baseDefense;
        this.currentMagicRes = this.baseMagicRes;

        // 遍历 activeDebuffs 列表，应用减防/减抗效果
        // Example:
        // for (BuffModel buff : activeDebuffs) {
        //     if (buff.getBaseBuff().getType().equals("DEF_RED")) {
        //         this.currentDefense *= (1 - buff.getBaseBuff().getValue());
        //     }
        // }
    }

    /**
     * 受到伤害，更新当前生命值
     * @param damage 实际受到的伤害值
     * @return 是否被击败 (HP <= 0)
     */
    public boolean takeDamage(double damage) {
        this.currentHP -= damage;
        return this.currentHP <= 0;
    }

    // --- 省略 Getter/Setter ---
    // 为了代码完整性，请根据需要添加所有字段的 Getter/Setter


}