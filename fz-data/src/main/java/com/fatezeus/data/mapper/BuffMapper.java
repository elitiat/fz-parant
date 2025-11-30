// com/fatezeus/data/mapper/BuffMapper.java
package com.fatezeus.data.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fatezeus.data.po.BuffPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BuffMapper extends BaseMapper<BuffPO> {
    // 继承了 BaseMapper 的所有 CRUD 方法
}