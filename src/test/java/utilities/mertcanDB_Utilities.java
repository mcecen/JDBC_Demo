package utilities;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static utilities.ReusableMethods.connection;

public class mertcanDB_Utilities {

    private static String url = "jdbc:mysql://195.35.59.18:3306/u201212290_qainstulearn";
    private static String username = "u201212290_qainstuser";
    private static String password = "A/s&Yh[qU0";

    /**
     * SQL sorgusunu çalıştırır ve integer değeri döndürür.
     * @param query SQL sorgusu
     * @param columnName Sonuç setindeki kolon adı
     * @return int değer
     */
    public static int getIntValue(String query, String columnName) {
        int value = 0;
        try (Connection conn = DriverManager.getConnection(url, username, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            if (rs.next()) {
                value = rs.getInt(columnName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return value;
    }

    /**
     * Status bazlı toplantı sayısını döndürür.
     * @param query SQL sorgusu
     * @return Map<status, count>
     */
    public static Map<String, Integer> getStatusCounts(String query) {
        Map<String, Integer> map = new HashMap<>();
        try (Connection conn = DriverManager.getConnection(url, username, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String status = rs.getString("status");
                int count = rs.getInt("count");
                map.put(status, count);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return map;
    }

    public static List<Map<String, Object>> getQueryResults(String query) {
        List<Map<String, Object>> results = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url, username, password);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.put(metaData.getColumnName(i), rs.getObject(i));
                }
                results.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }
}


