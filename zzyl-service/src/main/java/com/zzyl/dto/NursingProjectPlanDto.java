package com.zzyl.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 护理计划和项目关联DTO
 * 用于接收前端传递的护理项目参数
 */
@Data
public class NursingProjectPlanDto {

    @ApiModelProperty(value = "执行周期 0 天 1 周 2月")
    private Integer executeCycle;

    @ApiModelProperty(value = "执行频次")
    private Integer executeFrequency;

    @ApiModelProperty(value = "计划执行时间")
    private String executeTime;

    @ApiModelProperty(value = "项目id")
    private Long projectId;

    @ApiModelProperty(value = "备注")
    private String remark;
}
