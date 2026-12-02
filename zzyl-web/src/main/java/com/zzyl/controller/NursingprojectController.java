package com.zzyl.controller;

import com.zzyl.base.PageResponse;
import com.zzyl.base.ResponseResult;
import com.zzyl.service.NursingProjectService;
import com.zzyl.vo.NursingProjectVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nursing_project")
@Slf4j
@Api(tags = "护理项目管理")
public class NursingprojectController {
	@Autowired
	private NursingProjectService nursingProjectService;

	@GetMapping
	@ApiOperation(value = "分页查询护理项目")
	public ResponseResult<PageResponse<NursingProjectVo>> getByPage(
			String name, Integer status,
			@RequestParam(defaultValue = "1") Integer pageNum, @RequestParam(defaultValue = "10") Integer pageSize) {
		PageResponse<NursingProjectVo> nursingProjectPageInfo = nursingProjectService.getByPage(name, status, pageNum,
				pageSize);
		return ResponseResult.success(nursingProjectPageInfo);
	}

	@PostMapping
	@ApiOperation("新增护理项目")
	public ResponseResult add(
			@ApiParam(value = "护理项目数据传输对象", required = true) @RequestBody NursingProjectVo nursingProjectVo) {
		nursingProjectService.add(nursingProjectVo);
		return ResponseResult.success();
	}

	@GetMapping("/{id}")
	@ApiOperation(value = "根据ID查询护理项目")
	public ResponseResult<NursingProjectVo> getById(@PathVariable Long id) {
		NursingProjectVo nursingProjectVo = nursingProjectService.getById(id);
		return ResponseResult.success(nursingProjectVo);
	}

	@PutMapping("/{id}/status/{status}")
	@ApiOperation("启用禁用护理项目")
	public ResponseResult updateStatus(@PathVariable Long id, @PathVariable Integer status) {
		nursingProjectService.updateStatus(id, status);
		return ResponseResult.success();
	}

}
