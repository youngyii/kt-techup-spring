package com.kt.techup.ioc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// IoC 컨테이너에 Bean을 등록하는 클래스
@Configuration // 스프링 설정
public class BeanConfiguration {
	@Bean // 메서드의 반환값을 스프링 Bean으로 등록
	public Member member() { return new Member(); }
}