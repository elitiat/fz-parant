// com/fatezeus/data/mapper/UserMapper.java
package com.fatezeus.data.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fatezeus.data.po.UserPO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<UserPO> {
    // 继承了 BaseMapper 的所有 CRUD 方法
    UserPO selectByUsername(String username); // 可能用于登录查询
}