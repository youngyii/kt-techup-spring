package com.kt.techup.psa;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

// DB 선택용 Factory
@Configuration
public class DBConnectorSelectFactory {
	// PSA의 Factory 역할
	// 환경(application.yml의 db.select)에 따라 어떤 DB 구현체를 Bean으로 등록할지 결정
	// 코드는 안 바뀌고, 설정만 바꾸면 다른 DB 사용 가능

	// 방법은 여러가지가 있다.
	// 1. @Value("${db.select}") => 설정값 직접 읽어서 조건부 로직 가능
	// 		-> DBConnectorSelectFactoryWithValue
	// 2. @ConditionalOnProperty => db.select 값에 따라서 Bean 등록 여부를 결정
	// 		-> DBConnectorSelectFactory


	// prefix = "db" -> application.yml에서 db라는 키 아래
	// name = "select" -> db.select 값 읽음
	// havingValue = "mysql" -> 값이 mysql이면 Bean 등록
	@Bean
	@ConditionalOnProperty(prefix = "db", name = "select", havingValue = "mysql")
	public MysqlConnectorImpl mysqlConnectorImpl() { return new MysqlConnectorImpl(); }

	@Bean
	@ConditionalOnProperty(prefix = "db", name = "select", havingValue = "postgresql")
	public PostgresqlConnectorImpl postgresqlConnectorImpl() { return new PostgresqlConnectorImpl(); }

	@Bean
	@ConditionalOnProperty(prefix = "db", name = "select", havingValue = "mssql")
	public MSSQLConnectorImpl mSSQLConnectorImpl() { return new MSSQLConnectorImpl(); }
}
