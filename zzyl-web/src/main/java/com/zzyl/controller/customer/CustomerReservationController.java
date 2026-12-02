package com.zzyl.controller.customer;

import com.zzyl.base.PageResponse;
import com.zzyl.base.ResponseResult;
import com.zzyl.dto.VisitDto;
import com.zzyl.service.VisitService;
import com.zzyl.utils.UserThreadLocal;
import com.zzyl.vo.TimeSlotVo;
import com.zzyl.vo.VisitVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@Api(tags = "参观预约管理")
@RestController
@RequestMapping("/customer/reservation")
public class CustomerReservationController {

	@Autowired
	private VisitService visitService;

	@GetMapping("/cancelled-count")
	@ApiOperation("查询取消预约数量")
	public ResponseResult<Integer> getCancelledCount() {
		Long userId = UserThreadLocal.getUserId();
		Integer count = visitService.getCancelledCount(userId);
		return ResponseResult.success(count);
	}

	@GetMapping("/countByTime")
	@ApiOperation("查询每个时间段剩余预约次数")
	public ResponseResult<List<TimeSlotVo>> countByTime(
			@ApiParam(name = "time", value = "当前时间戳", required = true)
			@RequestParam Long time) {
		List<TimeSlotVo> timeSlots = visitService.countByTime(time);
		return ResponseResult.success(timeSlots);
	}

	@PostMapping("/")
	@ApiOperation("新增预约")
	public ResponseResult<Void> add(
			@ApiParam(name = "visitDto", value = "预约信息", required = true)
			@RequestBody VisitDto visitDto) {
		visitService.add(visitDto);
		return ResponseResult.success();
	}

	@GetMapping("/page")
	@ApiOperation("分页查询预约")
	public ResponseResult<PageResponse<VisitVo>> findPage(
			@ApiParam(name = "pageNum", value = "页码", required = true)
			@RequestParam(defaultValue = "1") int pageNum,
			@ApiParam(name = "pageSize", value = "每页数量", required = true)
			@RequestParam(defaultValue = "10") int pageSize,
			@ApiParam(name = "status", value = "状态", required = false)
			@RequestParam(required = false) Integer status) {
		PageResponse<VisitVo> pageResponse = visitService.findPageByUser(pageNum, pageSize, status);
		return ResponseResult.success(pageResponse);
	}

	@PutMapping("/{id}/cancel")
	@ApiOperation("取消预约")
	public ResponseResult<Void> cancel(
			@ApiParam(name = "id", value = "预约ID", required = true)
			@PathVariable Long id) {
		visitService.cancelVisit(id);
		return ResponseResult.success();
	}
}
