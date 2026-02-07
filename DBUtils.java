import java.sql.*;
public class DBUtils {
    static Connection con;
    static Statement stmt;
    private static void initConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                String url = "jdbc:mysql://localhost:3306/student_managment";
                String user = "root";
                String password = "arnav@anu";
                con = DriverManager.getConnection(url, user, password);
            }
            if (stmt == null || stmt.isClosed()) {
                stmt = con.createStatement();
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("DB init error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    static {
        initConnection();
    }
    public static void executeQuery(String query) {
        try{
            initConnection();
            if (stmt == null) {
                System.out.println("Cannot execute query: statement not initialized.");
                return;
            }
            stmt.execute(query);
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static ResultSet executeQueryGetResult(String query) {
        try{
            initConnection();
            if (stmt == null) {
                System.out.println("Cannot execute query: statement not initialized.");
                return null;
            }
            return stmt.executeQuery(query);
        } catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
}