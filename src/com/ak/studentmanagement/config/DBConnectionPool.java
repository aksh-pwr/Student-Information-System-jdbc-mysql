package com.ak.studentmanagement.config;

import javax.sql.DataSource;
import org.apache.commons.dbcp2.BasicDataSource;

public class DBConnectionPool {
	
	private static BasicDataSource ds = new BasicDataSource();

    static {
        ds.setUrl("jdbc:mysql://localhost:3306/student_management");
        ds.setUsername("root");
        ds.setPassword("aakash"); // change

        ds.setMinIdle(5);
        ds.setMaxIdle(10);
        ds.setMaxOpenPreparedStatements(100);

        System.out.println("DB Connection Pool Initialized");
    }

    public static DataSource getDataSource() {
        return ds;
    }
}
