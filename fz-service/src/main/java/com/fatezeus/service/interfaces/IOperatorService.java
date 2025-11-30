// com/fatezeus/service/interfaces/IOperatorService.java
package com.fatezeus.service.interfaces;

import com.fatezeus.data.po.OperatorPO;
import java.util.List;

public interface IOperatorService {
    /** 干员增删改查、数据校验 [cite: 113] */
    OperatorPO getById(Long id);
    List<OperatorPO> listAll();
    void addOperator(OperatorPO operator);
    // ...
    List<OperatorPO> listOperators(Integer classType, Integer rarity, String name);
    void updateOperator(OperatorPO operator);

    void deleteById(Long id);
}