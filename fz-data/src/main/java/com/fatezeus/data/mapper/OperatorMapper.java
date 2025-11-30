// com/fatezeus/data/mapper/OperatorMapper.java
package com.fatezeus.data.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fatezeus.data.po.OperatorPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper // 标识为 MyBatis Mapper
public interface OperatorMapper extends BaseMapper<OperatorPO> {
    // 继承了 BaseMapper 的所有 CRUD 方法
    List<OperatorPO> selectOperatorListByCriteria(@Param("classType") Integer classType,
                                                  @Param("rarity") Integer rarity,
                                                  @Param("name") String name);

    // 对应 XML 中的 updateOperatorSelective
    int updateOperatorSelective(OperatorPO operator);

}