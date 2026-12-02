package com.zzyl.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zzyl.base.PageResponse;
import com.zzyl.dto.VisitDto;
import com.zzyl.entity.Visit;
import com.zzyl.enums.BasicEnum;
import com.zzyl.enums.ReservationStatus;
import com.zzyl.exception.BaseException;
import com.zzyl.mapper.VisitMapper;
import com.zzyl.service.VisitService;
import com.zzyl.utils.UserThreadLocal;
import com.zzyl.vo.VisitVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
public class VisitServiceImpl implements VisitService {

    @Autowired
    private VisitMapper visitMapper;

    /**
     * 添加来访
     */
    @Override
    public void add(VisitDto dto) {
        // 否则，允许添加来访
        Visit visit = new Visit();
        BeanUtils.copyProperties(dto, visit);
        visit.setStatus(ReservationStatus.PENDING.getOrdinal());
        Long userId = UserThreadLocal.getUserId();
        if (userId == null) {
            userId = UserThreadLocal.getMgtUserId();
        }
        visit.setCreateBy(userId);
        try {
            visitMapper.insert(visit);
        } catch (Exception e) {
            log.info(e + "");
            throw new BaseException(BasicEnum.TIME_ALREADY_RESERVATED_BY_PHONE);
        }
    }

    /**
     * 更新来访
     */
    @Override
    public void update(Long id, VisitDto dto) {
        Visit visit = visitMapper.findById(id);
        if (visit != null) {
            BeanUtils.copyProperties(dto, visit);
            visit.setId(id);
            visit.setUpdateTime(LocalDateTime.now());
            visitMapper.update(visit);
        }
    }

    /**
     * 取消来访
     */
    @Override
    public void cancelVisit(Long id) {
        Visit visit = visitMapper.findById(id);
        if (visit != null) {
            visit.setStatus(ReservationStatus.CANCELED.getOrdinal());
            visit.setUpdateTime(LocalDateTime.now());
            Long userId = UserThreadLocal.getUserId();
            if (userId == null) {
                userId = UserThreadLocal.getMgtUserId();
            }
            visit.setUpdateBy(userId);
            visitMapper.update(visit);
        }
    }

    /**
     * 根据id删除来访
     */
    @Override
    public void deleteById(Long id) {
        visitMapper.deleteById(id);
    }

    /**
     * 根据id查找来访
     */
    @Override
    public VisitVo findById(Long id) {
        Visit visit = visitMapper.findById(id);
        if (visit != null) {
            return convertToVO(visit);
        }
        return null;
    }

    /**
     * 查找所有来访
     * 
     * @param mobile 来访人手机号
     * @param time   来访时间
     */
    @Override
    public List<VisitVo> findAll(String mobile, LocalDateTime time) {
        // 计算24小时后的时间
        LocalDateTime endTime = time.plusHours(24);
        // 根据mobile和时间范围查询来访
        List<Visit> visits = visitMapper.findAll(mobile, time, endTime);
        return convertToVOList(visits);
    }

    /**
     * 分页查找来访
     * 
     * @param page      页码
     * @param size      每页大小
     * @param name      来访人姓名
     * @param phone     来访人手机号
     * @param status    来访状态
     * @param type      来访类型
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 来访列表
     */
    @Override
    public PageResponse<VisitVo> findByPage(int page, int size, String name, String phone, Integer status, Integer type,
            LocalDateTime startTime, LocalDateTime endTime) {
        PageHelper.startPage(page, size);
        Long userId = UserThreadLocal.getMgtUserId();
        ;
        Page<Visit> byPage = visitMapper.findByPage(page, size, name, phone, status, type, userId, startTime, endTime);
        return PageResponse.of(byPage, VisitVo.class);
    }

    /**
     * 将Visit转换为VisitVO
     */
    private VisitVo convertToVO(Visit visit) {
        return BeanUtil.toBean(visit, VisitVo.class);
    }

    /**
     * 将List<Visit>转换为List<VisitVO>
     */
    private List<VisitVo> convertToVOList(List<Visit> visits) {
        return visits.stream().map(this::convertToVO).collect(Collectors.toList());
    }

    @Override
    public Integer getCancelledCount(Long userId) {
        return visitMapper.countCancelledByUserId(userId);
    }

    @Override
    public List<com.zzyl.vo.TimeSlotVo> countByTime(Long time) {
        List<com.zzyl.vo.TimeSlotVo> timeSlots = new java.util.ArrayList<>();

        // 生成21个时间段，从8:00开始到18:00，每半小时一个时间段
        String[] times = new String[] {
                "08:00", "08:30", "09:00", "09:30", "10:00", "10:30", "11:00", "11:30", "12:00",
                "12:30", "13:00", "13:30", "14:00", "14:30", "15:00", "15:30", "16:00", "16:30",
                "17:00", "17:30", "18:00"
        };

        for (String slot : times) {
            com.zzyl.vo.TimeSlotVo timeSlotVo = new com.zzyl.vo.TimeSlotVo();
            timeSlotVo.setTime(slot);
            timeSlotVo.setCount(5); // 默认剩余5个名额，实际需要根据预约情况查询
            timeSlots.add(timeSlotVo);
        }

        return timeSlots;
    }

    @Override
    public com.zzyl.base.PageResponse<com.zzyl.vo.VisitVo> findPageByUser(int pageNum, int pageSize, Integer status) {
        PageHelper.startPage(pageNum, pageSize);
        Long userId = UserThreadLocal.getUserId();
        Page<Visit> byPage = visitMapper.findByPage(pageNum, pageSize, null, null, status, null, userId, null, null);
        return com.zzyl.base.PageResponse.of(byPage, com.zzyl.vo.VisitVo.class);
    }

}
