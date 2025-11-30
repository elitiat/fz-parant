package com.fatezeus.core.engine;

// com/fatezeus/core/engine/BattleSimulator.java


import com.fatezeus.common.entity.BattleResult; // 假设 BattleResult 在 common 中
import com.fatezeus.core.model.DamageCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 战斗模拟主流程类，对时间进行循环推进
 */
@Component
public class BattleSimulator {
    @Autowired
    private  DamageCalculator damageCalculator;
    /**
     * 执行战斗模拟。
     * @param context 战斗上下文
     * @return 战斗结果
     */
    public BattleResult simulate(BattleContext context) {
        // 初始化战斗时间
        context.setCurrentTime(0.0);

        // 核心循环：在模拟时长内推进时间
        while (context.getCurrentTime() < context.getSimulationDuration()) {

            // 1. Buff/技能状态更新
            updateStates(context);

            // 2. 查找下一个事件点 (如下次攻击时间、技能开启/结束时间)
            double timeToNextEvent = findNextEventTime(context);

            // 3. 推进时间到下一个事件点或时间步长
            double step = Math.min(BattleContext.TIME_STEP, timeToNextEvent);
            context.advanceTime(step);

            // 4. 处理发生的事件 (如攻击、技能触发/结束)
            processEvents(context);
        }

        // 5. 整理结果并返回
        return generateResult(context);
    }

    // --- 辅助方法框架（需在详细设计中实现） ---

    private void updateStates(BattleContext context) {
        // 更新 Buff 持续时间、技能冷却时间等
    }

    private double findNextEventTime(BattleContext context) {
        // 找出所有干员的下次攻击时间、技能冷却完毕时间等，返回最近的时间差
        return 0.0;
    }

    private void processEvents(BattleContext context) {
        // 遍历所有干员，检查是否达到攻击时间，如果是，则调用 DamageCalculator
        // 检查是否有技能达到 SP 消耗或持续时间结束
    }

    private BattleResult generateResult(BattleContext context) {
        // 从 context 中提取总伤害、DPS 曲线等数据 [cite: 157]
        BattleResult result = new BattleResult();
        // TODO: 结果提取逻辑
        return result;
    }
}