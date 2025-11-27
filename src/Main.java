import java.sql.*;
import java.time.LocalTime;
import java.util.*;

public class Main {

    static final String DB_URL = "jdbc:postgresql://localhost:5432/gestion_cinema_db";
    static final String USER = "postgres";
    static final String PASS = "samihadi120";
    static final String QUERY = "SELECT id, nom, email FROM spectateur";

    public static void main(String[] args) {

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(QUERY)) {
            while (rs.next()) {
                System.out.print("ID: " + rs.getInt("id"));
                System.out.print(", nom: " + rs.getString("nom"));
                System.out.print(", email: " + rs.getString("email"));
                System.out.println();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }



        Film film1 = new Film(1, "Vikings", "Action", 90.0);
        Seance seance1 = new Seance(film1, LocalTime.of(10, 30), "Salle 1", 100);


        Spectateur s1 = new Spectateur(1, "Ahmed", "ahmed@gmail.com");
        Reservation rs1= new Reservation(1,12, true,seance1,s1);

//        for(Reservation reserv : reservations){
//            Ticket ticket = new Ticket(60.90,reserv,"Carte Boncaire" );
//            tickets.add(ticket);
//        }
//        // show them all
//        for(Film movie :films){
//            movie.afficher();
//            System.out.println("Seances :");
//            for(Seance S : seances){
//                S.afficher();
//            }
//            System.out.println("--------------");
//        }
//        System.out.println("\n ======== Spectateur et Reservation ========");
//        for(Reservation res : reservations){
//            res.afficher();
//            System.out.println("------------------------");
//        }
//        System.out.println("\n========= Tickets========");
//        for(Ticket tk :tickets){
//            tk.printTicket();
//    }
}}
