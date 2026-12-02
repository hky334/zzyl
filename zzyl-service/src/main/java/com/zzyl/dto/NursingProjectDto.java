package com.zzyl.dto;

import com.zzyl.base.BaseDto;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 护理项目查询DTO
 * 用于接收护理项目分页查询参数
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class NursingProjectDto extends BaseDto {

    @ApiModelProperty(value = "护理项目名称")
    private String name;

    @ApiModelProperty(value = "页码")
    private Integer pageNum;

    @ApiModelProperty(value = "每页条数")
    private Integer pageSize;

    @ApiModelProperty(value = "状态（0：禁用，1：启用）")
    private Integer status;

}
