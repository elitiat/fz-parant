// com/fatezeus/data/mapper/SceneMapper.java
package com.fatezeus.data.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fatezeus.data.po.ScenePO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SceneMapper extends BaseMapper<ScenePO> {
    // 继承了 BaseMapper 的所有 CRUD 方法
}