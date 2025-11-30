// com/fatezeus/data/po/SkillPO.java
package com.fatezeus.data.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fatezeus.common.entity.BaseEntity; // BaseEntity 包含 create_time/update_time
import lombok.Data;

@TableName("t_skill")
@Data
public class SkillPO extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id; // 主键ID [cite: 405]
    private Long operatorId; // 所属干员ID [cite: 406]
    private String name; // 技能名称 [cite: 407]
    private Integer skillIndex; // 技能序号(1/2/3) [cite: 408]
    private Integer spCost; // 技能消耗SP [cite: 409]
    private Integer initSp; // 初始SP [cite: 410]
    private Double duration; // 持续时间(秒,0为瞬发) [cite: 411]
    private Double atkMultiplier; // 攻击倍率(如2.0代表+200%) [cite: 412]
    private Integer attackCount; // 单次攻击连击数(默认1) [cite: 413]
    private Double intervalChange; // 攻速变化(秒,负数变快) [cite: 414]
    private Integer damageType; // 技能开启后的伤害类型(NULL则不变) [cite: 415]
    private Integer maxTarget; // 最大攻击目标数 [cite: 416]
    private String description; // 技能描述 [cite: 417]
    private String extraConfig; // 扩展配置(JSON格式) [cite: 418]

    // 省略 Getter/Setter...
}