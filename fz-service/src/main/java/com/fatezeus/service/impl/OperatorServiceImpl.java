package com.fatezeus.service.impl;
// com/fatezeus/service/impl/OperatorServiceImpl.java


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fatezeus.data.mapper.OperatorMapper;
import com.fatezeus.data.po.OperatorPO;
import com.fatezeus.service.interfaces.IOperatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OperatorServiceImpl implements IOperatorService {
    @Autowired
    private  OperatorMapper operatorMapper;


    @Override
    public OperatorPO getById(Long id) {
        // 直接调用 DAO/Mapper 层获取数据
        return operatorMapper.selectById(id);
    }

    @Override
    public List<OperatorPO> listAll() {
        // 查询所有干员列表
        return operatorMapper.selectList(new QueryWrapper<>());
    }

    @Override
    public void addOperator(OperatorPO operator) {
        // 业务逻辑：数据校验（例如检查名称是否重复、核心属性是否为空）
        // 校验逻辑应写在这里，但为简化示例，此处略过
        if (operator.getName() == null || operator.getBaseAtk() == null) {
            // throw new BusinessException(400, "干员名称或攻击力不能为空");
            System.err.println("Validation Error: Missing required fields.");
        }

        // 调用 DAO/Mapper 层进行插入
        operatorMapper.insert(operator);
    }

    // 其他方法（更新、删除等）类似实现...
    // 示例：查询方法使用动态 SQL
    @Override
    public List<OperatorPO> listOperators(Integer classType, Integer rarity, String name) {
        // 业务层在这里决定使用哪个查询方法
        return operatorMapper.selectOperatorListByCriteria(classType, rarity, name);
    }

    // 示例：更新方法使用动态 SQL
    @Override
    public void updateOperator(OperatorPO operator) {
        // 业务逻辑校验...
        if (operator.getId() == null) {
            // throw new BusinessException(400, "更新ID不能为空");
        }
        operatorMapper.updateOperatorSelective(operator);
    }

    @Override
    public void deleteById(Long id) {
        operatorMapper.deleteById(id);
    }

}