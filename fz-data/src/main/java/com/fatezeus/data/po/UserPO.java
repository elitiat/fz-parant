// com/fatezeus/data/po/UserPO.java
package com.fatezeus.data.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.time.LocalDateTime;

@TableName("t_user")
public class UserPO {
    @TableId(value = "user_id", type = IdType.AUTO)
    private Long userId; // 用户ID [cite: 468]
    private String username; // 账号 [cite: 469]
    private String password; // 密码 [cite: 470]
    private String nickname; // 昵称 [cite: 471]
    private String email; // 邮箱 [cite: 472]
    private String status; // 状态 (0正常 1停用) [cite: 473]
    private LocalDateTime createTime; // 创建时间 [cite: 474]

    // 省略 Getter/Setter...
}