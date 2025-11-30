// com/fatezeus/data/mapper/SkillMapper.java
package com.fatezeus.data.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fatezeus.data.po.SkillPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SkillMapper extends BaseMapper<SkillPO> {
    // 自动继承了所有基础 CRUD 方法
    // 可以添加自定义方法，例如：List<SkillPO> selectByOperatorId(Long operatorId);
}