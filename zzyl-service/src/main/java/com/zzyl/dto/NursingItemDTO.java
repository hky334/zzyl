package com.zzyl.dto;

import com.zzyl.base.BaseDto;
import lombok.Data;
import java.math.BigDecimal;
/**
 * 护理项目请求DTO
 * 用于接收前端传递的护理项目新增/编辑参数
 */
@Data
public class NursingItemDTO extends BaseDto {

    /**
     * 项目图片URL
     */
    private String image;

    /**
     * 项目名称
     */
    private String name;

    /**
     * 护理要求说明
     */
    private String nursingRequirement;

    /**
     * 排序号（数字越小越靠前）
     */
    private Integer orderNo;

    /**
     * 项目价格（单位：元，必须使用BigDecimal避免精度丢失）
     */
    private BigDecimal price;

    /**
     * 项目状态
     * 建议枚举值：0-禁用 1-启用（根据实际业务调整）
     */
    private Integer status;

    /**
     * 计量单位（如：次、天、个）
     */
    private String unit;
}