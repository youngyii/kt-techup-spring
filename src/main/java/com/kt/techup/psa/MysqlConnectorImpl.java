package com.kt.techup.psa;

public class MysqlConnectorImpl implements DBConnector {
	@Override
	public void connect() { System.out.println("MySQL DB connected"); }

	@Override
	public void save() { System.out.println("MySQL DB saved"); }

	@Override
	public void disconnect() { System.out.println("MySQL DB disconnected"); }
}
