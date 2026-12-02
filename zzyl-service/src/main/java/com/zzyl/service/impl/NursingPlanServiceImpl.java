package com.zzyl.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzyl.base.PageResponse;
import com.zzyl.mapper.NursingPlanMapper;
import com.zzyl.service.NursingPlanService;
import com.zzyl.vo.NursingPlanVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NursingPlanServiceImpl implements NursingPlanService {

	@Autowired
	private NursingPlanMapper nursingPlanMapper;

	@Override
	public List<NursingPlanVo> select() {
		return nursingPlanMapper.select();
	}

	@Override
	public PageResponse<NursingPlanVo> selectByPage(String name, Integer status, Integer pageNum, Integer pageSize) {
		PageHelper.startPage(pageNum, pageSize);
		Page<NursingPlanVo> nursingPlanPage = nursingPlanMapper.selectByPage(name, status);
		return PageResponse.of(nursingPlanPage, NursingPlanVo.class);
	}
}
