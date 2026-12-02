package com.zzyl.vo;

import com.zzyl.base.BaseVo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 护理计划视图对象
 */
@Data
public class NursingPlanVo extends BaseVo {

	@ApiModelProperty(value = "排序号")
	private Integer sortNo;

	@ApiModelProperty(value = "计划名称")
	private String planName;

	@ApiModelProperty(value = "状态（0：禁用，1：启用）")
	private Integer status;

	@ApiModelProperty(value = "创建人姓名")
	private String creator;

}
