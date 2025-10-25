package com.kt.techup.psa;

public class PSAMain {
	public static void main(String[] args) {
		// PSA (Portable Service Abstract) 일관된 서비스 추상화
		// 기술이 달라도 일관된 방식으로 서비스 사용 가능
		// 인터페이스로 추상화 -> 여러 구현체 중 선택 가능

		// AService -> AServiceImpl1, AServiceImpl2, ...
		// RDBMS -> MySQL, PostgreSQL, MSSQL, Oracle, MariaDB, H2
		// NOSQL -> MongoDB, Redis, ElasticSearch

		// 어노테이션으로 추상화 가능
		// @Transactional -> DB 종류와 관계없이 트랜잭션 보장
		// @Cacheable -> 캐시 종류와 관계없이 캐시 보장
	}
}
