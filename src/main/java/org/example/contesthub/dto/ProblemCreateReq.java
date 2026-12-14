package org.example.contesthub.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProblemCreateReq
{
    @NotBlank(message = "未填写题号")
    private String code;
    @NotBlank(message = "未填写题目标题")
    private String title;
    @NotBlank(message = "未填写题目难度")
    private String difficulty;
    private String sourceAuthor;
    @NotBlank(message = "未填写题目正文")
    private String content;
}
