package org.example.contesthub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

//竞赛报名表
@Data
@TableName("contest_registration")
public class ContestRegistration
{
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long contestId;
    private Long userId;
    private String remark;
    private Integer status;
    private LocalDateTime createTime;
}
