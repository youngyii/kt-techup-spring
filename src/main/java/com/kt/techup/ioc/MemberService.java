package com.kt.techup.ioc;

import org.springframework.context.support.GenericApplicationContext;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service // 스프링이 관리하는 Bean임
public class MemberService {
	// 생성자 주입
	// MemberService 객체가 만들어질 때, IoC 컨테이너가 genericApplicationContext를 주입
	private final GenericApplicationContext genericApplicationContext;

	// MemberService는 ApplicationContext를 직접 new하지 않음(DI) -> 스프링이 대신 주입
	public MemberService(GenericApplicationContext genericApplicationContext) {
		this.genericApplicationContext = genericApplicationContext;
	}

	@PostConstruct // Bean이 생성되고 DI가 끝난 뒤 자동 실행되는 초기화 메서드
	void init() {
		System.out.println("MemberService initialized");
		registerBean();
	}

	public void registerBean() {
		// 스프링 컨테이너에서 Bean을 이름으로 꺼내옴
		// Bean 이름: 클래스명 첫 글자만 소문자로 바꾼 카멜케이스 (member)
		var p1 = genericApplicationContext.getBean("p1");
		System.out.println("p1 = " + p1);
	}

	public void aspect() {
		System.out.println("Aspect method called");
	}

	@PreDestroy // Bean이 컨테이너에서 제거되기 직전에 호출되는 종료 메서드
	void destory() { System.out.println("MemberService destroyed"); }
}
