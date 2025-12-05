package dao;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBUtil {

    private static Connection conn;

    public static Connection getConnection(){

        if (conn!=null){
            return conn;
        }
        try {
            FileInputStream fi = new FileInputStream("db.properties");
            Properties p = new Properties();
            p.load(fi);

            String dbdriver = p.getProperty("dbdriver");
            String dburl = p.getProperty("dburl");
            String dbuser = p.getProperty("dbuser");
            String dbpass = p.getProperty("dbpass");
            Class.forName("oracle.jdbc.driver.OracleDriver");

            conn = DriverManager.getConnection(dburl, dbuser, dbpass);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return conn;

    }

}
