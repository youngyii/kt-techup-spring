package com.kt.techup.psa;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.kt.techup.ioc.MemberService;
import com.kt.techup.ioc.NoticeService;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class PSATest {
	@Autowired
	private UserServiceImpl userService;

	@Autowired
	private BannerServiceImpl bannerService;

	@Test
	void PSA_테스트() {
		userService.register();
		System.out.println("======================");
		bannerService.register();
	}
}
