package com.zzyl.service;

import com.zzyl.dto.UserLoginRequestDto;
import com.zzyl.vo.LoginVo;
import org.springframework.stereotype.Service;

@Service
public interface MemberService {

	LoginVo login(UserLoginRequestDto userLoginRequestDto);
}
