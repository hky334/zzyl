package com.zzyl.service;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
public interface WechatService {
	String getOpenid(String code);

	String getPhone(String phoneCode);
}
