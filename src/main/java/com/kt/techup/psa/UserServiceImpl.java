package com.kt.techup.psa;

import org.springframework.stereotype.Service;

// DI(Dependency Injection) : 의존성 주입
// 1. 생성자 주입 (권장)
// 2. 필드 주입 @Autowired, @Inject (테스트용으로만 추천)
// 3. setter 주입 (선택적 의존성 가능)

// 구현체가 2개이상일 경우에는 하나를 골라줘야함
// @Qualifier("beanName") -> 특정 Bean 주입
// @Primary -> 기본으로 주입될 Bean 지정
// 이름주입 -> Bean 이름과 변수명 일치 시 자동 주입 (postgresqlConnectorImpl)

// PSA + Factory 패턴
// PSA는 여러 구현체 중 하나를 선택해야 하는 문제를 해결
// Factory 패턴과 결합해 실제 DB 종류나 기술 신경쓰지 않고 코드 작성 가능

@Service
public class UserServiceImpl {
	private final DBConnector dbConnector;

	// 생성자 주입 : IoC 컨테이너가 자동으로 알맞은 구현체 주입
	public UserServiceImpl(DBConnector dbConnector) {
		this.dbConnector = dbConnector;
	}

	public void register() {
		dbConnector.connect();
		dbConnector.save();
		dbConnector.disconnect();
	}
}
