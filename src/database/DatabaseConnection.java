package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {

        try {

            String url = "jdbc:postgresql://aws-1-ap-northeast-1.pooler.supabase.com:6543/postgres?user=postgres.bjgafvxkqorokycbmmzr&password=Sh@ineashly029";
            String user = "postgres";
            String password = "Sh@ineashly029";

            return DriverManager.getConnection(url, user, password);

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }
}