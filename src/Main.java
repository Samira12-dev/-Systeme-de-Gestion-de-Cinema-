<<<<<<< HEAD
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
=======
import java.sql.*;
>>>>>>> b074c6c98226a5ead468df70167775299d2f27ed
public class Main {
<<<<<<< HEAD
    public static void main(String[] args) {
<<<<<<< HEAD
        // connect java with database

        List<Film> films = new ArrayList<>();
        Film film1 = new Film(1, "Vikings", "Action", 90.0);
        Film film2 = new Film(2, "twillight", "Action", 120.0);
        films.add(film1);
        films.add(film2);

        List<Seance> seances = new ArrayList<>();
        Seance seance1 = new Seance(film1, LocalTime.of(10, 30), "Salle 1", 100);
        Seance seance2 = new Seance(film1, LocalTime.of(14, 0), "Salle 1", 100);
        Seance seance3 = new Seance(film2, LocalTime.of(12, 0), "Salle 2", 80);
        seances.add(seance1);
        seances.add(seance2);
        seances.add(seance3);

        List<Spectateur> spectateurs = new ArrayList<>();
        Spectateur s1 = new Spectateur(1, "Ahmed", "ahmed@gmail.com");
        Spectateur s2 = new Spectateur(2, "Sara", "sara@gmail.com");
        spectateurs.add(s1);
        spectateurs.add(s2);

        List<Reservation> reservations = new ArrayList<>();
        Reservation rs1= new Reservation(1,12, true,seance2,s1);
        Reservation rs2= new Reservation(1,12, true,seance1,s2);
        reservations.add(rs1);
        reservations.add(rs2);
        // ticket
        List<Ticket> tickets = new ArrayList<>();
         for(Reservation reserv : reservations){
             Ticket ticket = new Ticket(60.90,reserv,"Carte Boncaire" );
             tickets.add(ticket);
         }
        // show them all
        for(Film movie :films){
            movie.afficher();
            System.out.println("Seances :");
            for(Seance S : seances){
                S.afficher();
            }
            System.out.println("--------------");
        }
        System.out.println("\n ======== Spectateur et Reservation ========");
        for(Reservation res : reservations){
            res.afficher();
            System.out.println("------------------------");
        }
        System.out.println("\n========= Tickets========");
        for(Ticket tk :tickets){
            tk.printTicket();
=======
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
>>>>>>> b074c6c98226a5ead468df70167775299d2f27ed
        }
    }
}
