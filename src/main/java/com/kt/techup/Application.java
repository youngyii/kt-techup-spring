package com.kt.techup;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		// 스프링 부트 서버 시작
		// -> 내장 톰캣 서버 자동 실행
	}
}
/*
1. Application 실행 → Spring Boot 시작
2. AService, MemberService, NoticeService, BeanConfiguration 등 Bean 등록
3. AService 실행 시 Person Bean 등록
4. MemberService가 p1 Bean 조회 (AService가 만든 것 확인)
5. NoticeService 실행 시 StopWatchAspect가 시간 측정
*/