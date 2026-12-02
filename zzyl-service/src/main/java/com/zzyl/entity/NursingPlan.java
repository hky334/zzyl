package com.zzyl.entity;

import com.zzyl.base.BaseEntity;
import lombok.Data;

/**
 * 实体类：NursingPlan（护理计划）
 */
@Data
public class NursingPlan extends BaseEntity {

    /**
     * 排序号
     */
    private Integer sortNo;

    /**
     * 计划名称
     */
    private String planName;

    /**
     * 状态（0：禁用，1：启用）
     */
    private Integer status;
}
