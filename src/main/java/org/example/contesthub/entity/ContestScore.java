package org.example.contesthub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

//竞赛成绩表
@Data
@TableName("contest_score")
public class ContestScore
{
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long contestId;
    private Long userId;
    private Integer solvedCount;
    private Integer penaltyMinutes;
    private Integer rankNo;
    private LocalDateTime createTime;
}
