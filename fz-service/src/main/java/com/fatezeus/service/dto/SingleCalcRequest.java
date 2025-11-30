
package com.fatezeus.service.dto;

import lombok.Data;

import java.util.List;

/**
 * 单干员伤害计算请求 DTO
 */
@Data
public class SingleCalcRequest {

    private Long operatorId;      // 干员 ID 
    private Long sceneId;         // 场景 ID 
    private Object buffConfig;    // Buff 配置 (可以是 List<Long> 或复杂对象) 
    private Integer simDuration;  // 战斗时长 (可选，如果未指定则使用 Scene 中的默认时长)



    // 省略 Getter, Setter, Constructors...
}