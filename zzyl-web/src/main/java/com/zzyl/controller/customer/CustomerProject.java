package com.zzyl.controller.customer;

import com.zzyl.base.ResponseResult;
import com.zzyl.dto.NursingProjectDto;
import com.zzyl.service.NursingProjectService;
import com.zzyl.vo.NursingProjectVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zzyl.base.PageResponse;

@RequestMapping("customer/orders")
@Slf4j
@RestController
public class CustomerProject {
	@Autowired
	private NursingProjectService nursingProjectService;

	@GetMapping("project/page")
	public ResponseResult<PageResponse<NursingProjectVo>> getProject(NursingProjectDto nursingProjectDto) {
		PageResponse<NursingProjectVo> pageResponse = nursingProjectService.getByPage(nursingProjectDto);
		return ResponseResult.success(pageResponse);
	}

	@GetMapping("project/{id}")
	public ResponseResult<NursingProjectVo> getProjectById(@PathVariable Long id) {
		NursingProjectVo nursingProjectVo = nursingProjectService.getById(id);
		return ResponseResult.success(nursingProjectVo);
	}

}