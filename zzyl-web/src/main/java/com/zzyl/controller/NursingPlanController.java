package com.zzyl.controller;

import com.zzyl.base.PageResponse;
import com.zzyl.base.ResponseResult;
import com.zzyl.service.NursingPlanService;
import com.zzyl.vo.NursingPlanVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nursing")
@Slf4j
@Api(tags = "护理计划管理")
public class NursingPlanController {
	@Autowired
	private NursingPlanService nursingPlanService;

	@GetMapping("/plan")
	@ApiOperation("查询所有护理计划")
	public ResponseResult<List<NursingPlanVo>> select() {
		List<NursingPlanVo> nursingPlanVoList = nursingPlanService.select();
		return ResponseResult.success(nursingPlanVoList);
	}

	@GetMapping("/plan/search")
	@ApiOperation("条件分页查询护理计划")
	public ResponseResult<PageResponse<NursingPlanVo>> selectByPage(
			String name, Integer status,
			@RequestParam(defaultValue = "1") Integer pageNum,
			@RequestParam(defaultValue = "10") Integer pageSize) {
		PageResponse<NursingPlanVo> pageResponse = nursingPlanService.selectByPage(name, status, pageNum, pageSize);
		return ResponseResult.success(pageResponse);
	}

	// @PostMapping("/plan")
	// @ApiOperation("新增护理计划")
	// public ResponseResult insertPlan()


}
