package com.kt.techup.ioc;

import org.springframework.stereotype.Service;

@Service // Service 역할 Bean
// (StopWatchAspect) AOP가 적용되는 대상 Bean, 즉 Target
public class NoticeService {
	public void create() { System.out.println("공지사항을 등록합니다."); }
	public void update() { System.out.println("공지사항을 수정합니다."); }
	public void delete() { System.out.println("공지사항을 삭제합니다."); }
}
