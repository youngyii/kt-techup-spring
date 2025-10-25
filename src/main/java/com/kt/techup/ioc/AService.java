package com.kt.techup.ioc;

import org.springframework.context.support.GenericApplicationContext;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service // Service 역할 Bean
public class AService {
	private final GenericApplicationContext genericApplicationContext; // IoC 컨테이너
	private final NoticeService noticeService;

	public AService(GenericApplicationContext genericApplicationContext, NoticeService noticeService) {
		this.genericApplicationContext = genericApplicationContext;
		this.noticeService = noticeService;
	}

	// Spring이 AService를 생성하자마자 자동 호출
	@PostConstruct
	void init() {
		System.out.println("AService initialized");
		test();
	}

	// p1이라는 이름으로 Person 객체를 Bean으로 등록
	public void test() {genericApplicationContext.registerBean("p1", Person.class); }
}
