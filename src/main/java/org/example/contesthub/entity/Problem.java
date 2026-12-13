package org.example.contesthub.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

//题目表
@Data
@TableName("problem")
public class Problem
{
    @TableId(type = IdType.AUTO)
    private Long id;
    private String code;
    private String title;
    private String difficulty;
    private String sourceAuthor;
    private String content;
    @TableLogic
    private Integer delFlag;
}
