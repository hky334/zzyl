package com.zzyl.service;

import com.zzyl.base.PageResponse;
import com.zzyl.dto.NursingProjectDto;
import com.zzyl.vo.NursingProjectVo;

import java.util.List;

public interface NursingProjectService {

	PageResponse<NursingProjectVo> getByPage(String name, Integer status, Integer pageNum, Integer pageSize);

	void add(NursingProjectVo nursingProjectVo);

	NursingProjectVo getById(Long id);

	void updateStatus(Long id, Integer status);

	PageResponse<NursingProjectVo> getByPage(NursingProjectDto nursingProjectDto);
}
