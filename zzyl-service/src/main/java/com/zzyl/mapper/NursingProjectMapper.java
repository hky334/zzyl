package com.zzyl.mapper;

import com.github.pagehelper.Page;
import com.zzyl.entity.NursingProject;
import com.zzyl.vo.NursingProjectVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface NursingProjectMapper {

	Page<NursingProject> selectByPage(String name, Integer status);

	void insert(NursingProject nursingProject);

	NursingProject getById(Long id);

	void updateStatus(NursingProject nursingProject);
}
