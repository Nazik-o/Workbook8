package com.test;

import com.mysql.cj.jdbc.MysqlDataSource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class MySqlDataManager {

    private final DataSource dataSource;

    public MySqlDataManager(String db, String user, String password) throws SQLException {
        MysqlDataSource ds = new MysqlDataSource();
        ds.setServerName("localhost");
        ds.setPortNumber(3306);
        ds.setDatabaseName("northwind");
        ds.setUser("user67");
        ds.setPassword("yearup25");

        // extra options same as your URL:
        ds.setUseSSL(false);
        ds.setAllowPublicKeyRetrieval(true);
        ds.setServerTimezone("UTC");

        this.dataSource = ds;
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

}
