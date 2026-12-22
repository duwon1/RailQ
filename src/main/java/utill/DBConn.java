package utill;

import java.sql.Connection;
import java.sql.SQLException;

import org.apache.tomcat.dbcp.dbcp2.BasicDataSource;

public class DBConn {
    
    private static BasicDataSource ds;

    // 커넥션 얻기
    public static Connection getConnection() throws SQLException {
        return dataSource().getConnection();
    }

    private static synchronized BasicDataSource dataSource() {
        if (ds == null) {
            BasicDataSource pool = new BasicDataSource();
            pool.setDriverClassName("oracle.jdbc.OracleDriver");
            pool.setUrl(Env.get("DB_URL"));
            pool.setUsername(Env.get("DB_USER"));
            pool.setPassword(Env.get("DB_PASSWORD"));
            pool.setMaxTotal(20);
            pool.setMaxIdle(10);
            ds = pool;
        }
        return ds;
    }

    public static void close(AutoCloseable... resources) { // rs, pstmt, conn 순서중요!
        for (AutoCloseable res : resources) {
            try {
                if (res != null) res.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
