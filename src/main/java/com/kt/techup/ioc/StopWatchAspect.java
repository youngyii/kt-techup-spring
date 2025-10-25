package com.kt.techup.ioc;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

@Aspect		// 이 클래스가 AOP용임을 표시
@Component  // IoC 컨테이너가 관리하는 Bean으로 등록
public class StopWatchAspect { // 공통 관심사를 담은 모듈
	/* AOP 구성 요소
	1. Advice : 언제 적용 - @Before, @After, @Around
	2. Pointcut : 어디에 적용 - 특성 메서드, 클래스, 패키지 지정
		(→ execution(* com.kt.techup.ioc.*service.*(..)) )
	3. Join point : 실제 적용 지점 - 메서드 실행, 예외 발생 등
	4. Target : Advice가 적용되는 개체(Bean)
	5. Weaving : Advice를 Target에 적용하는 과정
		(→ 스프링 컨테이너가 실행 중 자동으로 연결)
	*/

	// Pointcut(어디에): ioc 패키지 안의 *Service 클래스 모든 메서드에 적용
	// *Service: 클래스 이름이 "Service"로 끝나는 클래스들 (MemberService, NoticeService ...)
	@Around("execution(* com.kt.techup.ioc.*service.*(..))")
	public Object measure(ProceedingJoinPoint joinPoint) throws Throwable {
		StopWatch stopWatch = new StopWatch();
		stopWatch.start();
		try {
			Thread.sleep(1000); // 1초 대기
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}

		// 메인 로직 실행
		var mainLogic = joinPoint.proceed();
		// StopWatch: 실행 시간 측정용, Advice(공통 관심사) 역할
		stopWatch.stop();
		System.out.println("걸린 시간: " + stopWatch.getTotalTimeMillis());

		return mainLogic;
	}
}
