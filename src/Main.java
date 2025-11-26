import java.sql.*;
public class Main {
<<<<<<< HEAD
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello");
=======
    static final String DB_URL = "jdbc:postgresql://localhost:5432/gestion_cinema_db";
    static final String USER = "postgres";
    static final String PASS = "samihadi120";
    static final String QUERY = "SELECT id, nom, email FROM spectateur";
>>>>>>> spectateur_Ticket

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(QUERY)) {

            while (rs.next()) {
                System.out.print("ID: " + rs.getInt("id"));
                System.out.print(", nom : " + rs.getString("nom"));
                System.out.print(", email : " + rs.getString("email"));
                System.out.println();
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
