package com.kt.techup.ioc;

// POJO 형태지만, AService에서 registerBean()을 통해 등록된 후 Bean이 됨
class Person {
	private String name;
	private int age;

	public Person() {
	}

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public String getName() { return name; }
	public int getAge() { return age; }
}
