package com.zzyl.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("时间段VO")
public class TimeSlotVo {
    @ApiModelProperty("时间段，如'08:00'")
    private String time;
    
    @ApiModelProperty("剩余可预约次数")
    private Integer count;
}
