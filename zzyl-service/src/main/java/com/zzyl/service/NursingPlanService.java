package com.zzyl.service;

import com.zzyl.base.PageResponse;
import com.zzyl.vo.NursingPlanVo;

import java.util.List;

public interface NursingPlanService {

	List<NursingPlanVo> select();

	PageResponse<NursingPlanVo> selectByPage(String name, Integer status, Integer pageNum, Integer pageSize);
}
