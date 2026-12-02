package com.zzyl.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzyl.base.PageResponse;
import com.zzyl.dto.NursingProjectDto;
import com.zzyl.entity.NursingProject;
import com.zzyl.mapper.NursingProjectMapper;
import com.zzyl.service.NursingProjectService;
import com.zzyl.vo.NursingProjectVo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class NursingProjectServiceImpl implements NursingProjectService {

	@Autowired
	private NursingProjectMapper nursingProjectMapper;

	@Override
	public PageResponse<NursingProjectVo> getByPage(String name, Integer status, Integer pageNum, Integer pageSize) {
		PageHelper.startPage(pageNum, pageSize);
		Page<NursingProject> nursingProjects = nursingProjectMapper.selectByPage(name, status);
		PageResponse<NursingProjectVo> projectVoPageResponse = PageResponse.of(nursingProjects, NursingProjectVo.class);
		return projectVoPageResponse;
	}

	@Override
	public void add(NursingProjectVo nursingProjectVo) {
		NursingProject nursingProject = new NursingProject();
		BeanUtils.copyProperties(nursingProjectVo, nursingProject);
		nursingProjectMapper.insert(nursingProject);
	}

	@Override
	public NursingProjectVo getById(Long id) {
		NursingProject nursingProject = nursingProjectMapper.getById(id);
		NursingProjectVo nursingProjectVo = new NursingProjectVo();
		BeanUtils.copyProperties(nursingProject, nursingProjectVo);
		return nursingProjectVo;
	}

	@Override
	public void updateStatus(Long id, Integer status) {
		NursingProject nursingProject = new NursingProject();
		nursingProject.setId(id);
		nursingProject.setStatus(status);
		nursingProjectMapper.updateStatus(nursingProject);
	}

	@Override
	public PageResponse<NursingProjectVo> getByPage(NursingProjectDto nursingProjectDto) {
		String name = nursingProjectDto.getName();
		Integer status = nursingProjectDto.getStatus();
		Integer pageNum = nursingProjectDto.getPageNum();
		Integer pageSize = nursingProjectDto.getPageSize();
		return getByPage(name, status, pageNum, pageSize);
	}
}
