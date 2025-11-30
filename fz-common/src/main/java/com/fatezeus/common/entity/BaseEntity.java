package com.fatezeus.common.entity;



import lombok.Data;

import java.time.LocalDateTime;
@Data
public class BaseEntity {
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // ... 省略 Getter/Setter ...

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}