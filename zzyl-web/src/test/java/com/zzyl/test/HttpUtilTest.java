package com.zzyl.test;

import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.http.Method;
import cn.hutool.json.JSONUtil;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

public class HttpUtilTest {
	@Test
	public void testGet() {
		String result = HttpUtil.get("https://www.baidu.com");
		System.out.println(result);
	}

	@Test
	public void testGetByParam() {
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("pageNum", 1);
		paramMap.put("pageSize", 10);
		String result = HttpUtil.get("http://localhost:9995/nursing_project", paramMap);
		System.out.println(result);
	}

	@Test
	public void testCreateGetRequest() {
		String url = "http://localhost:9995/nursing_project";
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("pageNum", 1);
		paramMap.put("pageSize", 10);
		HttpResponse response = HttpUtil.createRequest(Method.GET, url)
				.form(paramMap)
				.execute();
		if (response.getStatus() == 200) {
			System.out.println(response.body());
		}
	}


	@Test
	public void testPost(){
		String url = "http://localhost:9995/nursing_project";
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("name", "护理项目测试");
		paramMap.put("orderNo", 1);
		paramMap.put("unit", "次");
		paramMap.put("price", 10.00);
		paramMap.put("image", "https://yjy-slwl-oss.oss-cn-hangzhou.aliyuncs.com/ae7cf766-fb7b-49ff-a73c-c86c25f280e1.png");
		paramMap.put("nursingRequirement", "无特殊要求");
		paramMap.put("status", 1);
		String result = HttpUtil.post(url, JSONUtil.toJsonStr(paramMap));
		System.out.println(result);
	}

	@Test
	public void testCreatePostRequest(){
		String url = "http://localhost:9995/nursing_project";
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("name", "护理项目测试2");
		paramMap.put("orderNo", 1);
		paramMap.put("unit", "次");
		paramMap.put("price", 10.00);
		paramMap.put("image", "https://yjy-slwl-oss.oss-cn-hangzhou.aliyuncs.com/ae7cf766-fb7b-49ff-a73c-c86c25f280e1.png");
		paramMap.put("nursingRequirement", "无特殊要求");
		paramMap.put("status", 1);
		HttpResponse response = HttpUtil.createRequest(Method.POST, url)
				.body(JSONUtil.toJsonStr(paramMap))
				.execute();
		if(response.getStatus() == 200){
			System.out.println(response.body());
		}
	}
	@Test
	public void testWeater() {
		String url = "https://aliv18.data.moji.com/whapi/json/alicityweather/forecast24hours";
		String appcode = "66fc601e1d3d41f990cbe040566841c5";//修改成自己的appcode
		Map<String, Object> paramMap = new HashMap();
		paramMap.put("cityId", "886");

		HttpResponse response = HttpUtil.createRequest(Method.POST, url)
				.header("Authorization", "APPCODE " + appcode)
				.form(paramMap)
				.execute();
		if (response.getStatus() == 200) {
			System.out.println(response.body());
		}

	}
	@Test
	public void testkuaidi(){
		String url="https://lhkdcx.market.alicloudapi.com/express/query";
		String appcode2="90e575400d3748c087dcdc00cb031426";
		Map<String,Object> paramMap2=new HashMap<>();
		paramMap2.put("waybillNo","465362222417664");
		HttpResponse response = HttpUtil.createRequest(Method.POST, url)
				.header("Authorization", "APPCODE " + appcode2)
				.form(paramMap2)
				.execute();
		if (response.getStatus() == 200) {
			System.out.println(response.body());
		}
	}
}