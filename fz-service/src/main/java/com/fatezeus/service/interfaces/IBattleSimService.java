// com/fatezeus/service/interfaces/IBattleSimService.java
package com.fatezeus.service.interfaces;

import com.fatezeus.common.entity.BattleResult; // 假设 BattleResult 也在 common/core 模块

import java.util.List;

public interface IBattleSimService {
    /** 单干员模拟 [cite: 161] */
    BattleResult simulateSingle(Long operatorId, Long sceneId, Object buffConfig);
    /** 多干员组合模拟 [cite: 162] */
    BattleResult simulateTeam(List<Long> operatorIds, Long sceneId, Object buffConfig);


}