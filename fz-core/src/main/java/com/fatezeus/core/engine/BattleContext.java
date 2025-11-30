package com.fatezeus.core.engine;

// com/fatezeus/core/engine/BattleContext.java


import com.fatezeus.core.model.BuffModel;
import com.fatezeus.core.model.EnemyModel;
import com.fatezeus.core.model.OperatorModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 战斗上下文：存储当前战斗模拟的所有状态和参数
 */
@Data
public class BattleContext {
    private double currentTime = 0.0; // 当前时间 (秒)
    private int simulationDuration = 60; // 模拟总时长 (秒) [cite: 458]

    private List<OperatorModel> operatorModels = new ArrayList<>(); // 参战干员模型列表
    private List<EnemyModel> enemyTargets = new ArrayList<>(); // 当前场景的敌人状态
    private List<BuffModel> globalBuffs = new ArrayList<>(); // 战场Buff列表

    // 假设时间步长，用于离散时间模拟
    public static final double TIME_STEP = 0.01;

    public void advanceTime(double delta) {
        this.currentTime += delta;
    }

    public void addOperator(OperatorModel op) {
        this.operatorModels.add(op);
    }

    // 省略 Getter/Setter...
}