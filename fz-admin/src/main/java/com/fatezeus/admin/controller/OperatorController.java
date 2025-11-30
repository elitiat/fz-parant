// com/fatezeus/admin/controller/OperatorController.java
package com.fatezeus.admin.controller;

import com.fatezeus.common.entity.Result;
import com.fatezeus.data.po.OperatorPO;
import com.fatezeus.service.interfaces.IOperatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/operators") // 使用版本号和复数资源名
public class OperatorController {
    @Autowired
    private  IOperatorService operatorService;
    // ... 构造函数

    // 1. 获取资源列表 (GET /api/v1/operators?classType=1)
    @GetMapping
    public Result<List<OperatorPO>> listOperators(
            @RequestParam(required = false) Integer classType,
            @RequestParam(required = false) Integer rarity) {

        List<OperatorPO> list = operatorService.listOperators(classType, rarity, null);
        return Result.success(list);
    }

    // 2. 获取单个资源 (GET /api/v1/operators/{id})
    @GetMapping("/{id}")
    public Result<OperatorPO> getOperator(@PathVariable Long id) {
        OperatorPO op = operatorService.getById(id);
        if (op == null) {
            // throw new ResourceNotFoundException("干员不存在");
        }
        return Result.success(op);
    }

    // 3. 创建资源 (POST /api/v1/operators)
    @PostMapping
    public Result<Void> createOperator(@RequestBody OperatorPO operator) {
        // 返回 201 Created 状态码 (Controller 逻辑中返回 Result.success 即可)
        operatorService.addOperator(operator);
        return Result.success(null);
    }

    // 4. 更新资源 (PUT /api/v1/operators/{id}) - 整体替换
    @PutMapping("/{id}")
    public Result<Void> updateOperator(@PathVariable Long id, @RequestBody OperatorPO operator) {
        operator.setId(id);
        operatorService.updateOperator(operator); // 使用我们新的动态SQL更新
        return Result.success(null);
    }

    // 5. 删除资源 (DELETE /api/v1/operators/{id})
    @DeleteMapping("/{id}")
    public Result<Void> deleteOperator(@PathVariable Long id) {
        operatorService.deleteById(id); // 假设 Service 层封装了删除逻辑
        return Result.success(null);
    }
}