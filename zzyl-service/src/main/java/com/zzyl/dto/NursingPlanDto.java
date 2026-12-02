package com.zzyl.dto;

import com.zzyl.base.BaseDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 护理计划请求DTO
 * 用于接收前端传递的护理计划新增/编辑参数
 */
@Data
public class NursingPlanDto extends BaseDto {

    @ApiModelProperty(value = "计划名称")
    private String planName;

    @ApiModelProperty(value = "排序号")
    private Integer sortNo;

    @ApiModelProperty(value = "状态（0：禁用，1：启用）")
    private Integer status;

    @ApiModelProperty(value = "护理计划和项目关联列表")
    private List<NursingProjectPlanDto> projectPlans;
}
