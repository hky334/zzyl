package com.zzyl.mapper;

import com.zzyl.entity.Bed;
import com.zzyl.vo.BedVo;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface BedMapper {

	List<BedVo> getBedsByRoomId(Long roomId);

	@Insert("insert into bed (bed_number, bed_status, room_id, sort, create_time, update_time) " +
			"values (#{bedNumber}, #{bedStatus}, #{roomId}, #{sort}, NOW(), NOW())")
	@Options(useGeneratedKeys = true, keyProperty = "id")
	// 如果后续业务需要：比如给这个床位绑定护理员需要拿到这个返回的id
	int insert(Bed bed);

	// 【修改说明1】方法名简化为 selectById，符合通用命名规范
	@Select("select b.id, bed_number, bed_status, sort, room_id from bed b where id=#{id}")
	Bed selectById(Long id);

	// 更新床位
	@Update("update bed set bed_number = #{bedNumber}, sort = #{sort}, update_time = NOW() where id = #{id}")
	int updateById(Bed bed);

	// 删除床位
	@Delete("delete from bed where id = #{id}")
	void deleteBedById(Long id);

}
