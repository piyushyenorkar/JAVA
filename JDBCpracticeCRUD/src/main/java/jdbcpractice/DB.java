package jdbcpractice;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;
public class DB {
    public static final Properties p = new Properties();
    static{
        try(InputStream in = DB.class.getClassLoader().getResourceAsStream("db.properties")){
            if ( in == null) {
                throw new IllegalStateException("db.properties not found");
            }p.load(in);
        }catch(Exception e){
            throw new ExceptionInInitializerError(e);
        }
    }
    private DB(){}
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(p.getProperty("db.url"),p.getProperty("db.username"),p.getProperty("db.password"));
    }
}