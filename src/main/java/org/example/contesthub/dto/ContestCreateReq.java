package org.example.contesthub.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ContestCreateReq
{
    @NotBlank(message = "竞赛标题不能为空")
    private String title;
    @NotNull(message = "竞赛起始时间不能为空")
    private LocalDateTime startTime;
    @NotNull(message = "竞赛结束时间不能为空")
    private LocalDateTime endTime;
    @NotBlank(message = "未填写最大参赛人数")
    @Min(value = 1,message = "最大参赛人数至少为1")
    private Integer maxParticipants;
}
