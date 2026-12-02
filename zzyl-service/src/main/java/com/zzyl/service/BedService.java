package com.zzyl.service;

import com.zzyl.dto.BedDto;
import com.zzyl.entity.Bed;
import com.zzyl.vo.BedVo;

import java.util.List;

/**
 * 服务接口：BedService（床位管理服务）
 */
public interface BedService {


    /**
     * 通过房间ID检索床位
     * @param roomId 房间ID
     * @return 床位视图对象列表
     */
    List<BedVo> getBedsByRoomId(Long roomId);

    /**
     * 添加床位
     * @param bedDto 床位信息
     * @return 添加结果
     */
    int addBed(BedDto bedDto);

    BedVo getBed(Long id);

    int updateBed(BedDto bedDto);

    void deleteBedById(Long id);
}
