package com.kt.techup.psa;

public class MSSQLConnectorImpl implements DBConnector {
	@Override
	public void connect() { System.out.println("MSSQL DB connected"); }

	@Override
	public void save() { System.out.println("MSSQL DB saved"); }

	@Override
	public void disconnect() { System.out.println("MSSQL DB disconnected"); }
}
