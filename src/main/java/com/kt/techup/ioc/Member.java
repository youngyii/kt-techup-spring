package com.kt.techup.ioc;

// 원래 Member 클래스 자체는 일반 자바 객체였음(POJO)
// BeanConfiguration에서 @Bean으로 등록했기 때문에
// 스프링이 IoC 컨테이너 안에서 Bean으로 관리하게 됨
public class Member {
	private String name;
	private int age;

	public Member() {
	}

	public Member(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}
}
