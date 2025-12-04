package se.iths.connie.jdbctomysql.db;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DbConfig {
    private static final DbConfig INSTANCE = new DbConfig();
    private final Properties props = new Properties();

    private DbConfig() {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("application.properties")) {
            if (in == null) throw new IllegalStateException("application.properties saknas i classpath");
            props.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Kunde inte ladda application.properties", e);
        }
    }

    public static DbConfig getInstance() {
        return INSTANCE;
    }

    public Connection getConnection() throws Exception {
        String url = props.getProperty("db.url");
        String user = props.getProperty("db.user");
        String pw = props.getProperty("db.password");
        return DriverManager.getConnection(url, user, pw);
    }
}


