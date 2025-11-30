// com/fatezeus/user/controller/CalcController.java
package com.fatezeus.user.controller;

import com.fatezeus.common.entity.BattleResult;
import com.fatezeus.common.entity.Result;
import com.fatezeus.service.dto.SingleCalcRequest;
import com.fatezeus.service.interfaces.IBattleSimService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calc")
public class CalcController {

    private final IBattleSimService battleSimService;

    public CalcController(IBattleSimService battleSimService) {
        this.battleSimService = battleSimService;
    }

    // ... 构造函数 ...

    @PostMapping("/single")
    public Result<BattleResult> simulateSingle(@RequestBody SingleCalcRequest request) {
        // 参数校验（略）[cite: 98]
        BattleResult result = battleSimService.simulateSingle(
                request.getOperatorId(),
                request.getSceneId(),
                request.getBuffConfig()
        );
        return Result.success(result);
    }
}
// SingleCalcRequest 为一个 DTO，用于接收请求参数 [cite: 170]