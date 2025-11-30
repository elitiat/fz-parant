
package com.fatezeus.data.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@TableName("t_enemy")
@Data
public class EnemyPO {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String name; // 敌人名称 [cite: 428]
    private Integer defense; // 护甲(防御力) [cite: 429]
    private Integer magicRes; // 法术抗性(0-100) [cite: 430]
    private Integer hp; // 生命值 [cite: 431]
    private Integer count; // 数量(默认1) [cite: 432]
    private Integer type; // 类型(0:普通 1:精英 2:领袖) [cite: 433]

    // 省略 Getter/Setter...
}