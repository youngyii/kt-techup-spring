package com.kt.techup.psa;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

// DB 선택용 Factory
// 설정 파일(application.yml)에 있는 db.select 값에 맞는 DBConnector 구현체를 직접 만듦
/*
@Configuration
public class DBConnectorSelectFactoryWithValue {
	@Value("${db.select}")
	private String select;

	public DBConnector dbConnector() {
		if ("mysql".equalsIgnoreCase(select)) {
			return new MysqlConnectorImpl();
		} else if ("postgresql".equalsIgnoreCase(select)) {
			return new PostgresqlConnectorImpl();
		} else {
			throw new IllegalArgumentException("Unknown DB select value: " + select);
		}
	}
}
*/