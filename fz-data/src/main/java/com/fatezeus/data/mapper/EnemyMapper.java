package com.fatezeus.data.mapper;
// com/fatezeus/data/mapper/EnemyMapper.java


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fatezeus.data.po.EnemyPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface EnemyMapper extends BaseMapper<EnemyPO> {
    // 自动继承了所有基础 CRUD 方法
}