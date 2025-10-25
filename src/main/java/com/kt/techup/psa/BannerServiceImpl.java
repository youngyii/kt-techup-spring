package com.kt.techup.psa;

import org.springframework.stereotype.Service;

@Service
public class BannerServiceImpl {
	private final DBConnector dbConnector;

	public BannerServiceImpl(DBConnector dbConnector) {
		this.dbConnector = dbConnector;
	}

	public void register() {
		dbConnector.connect();
		dbConnector.save();
		dbConnector.disconnect();
	}
}
