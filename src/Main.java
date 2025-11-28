import java.sql.*;
import java.time.LocalTime;
import java.util.*;

public class Main {

    static final String DB_URL = "jdbc:postgresql://localhost:5432/gestion_cinema_db";
    static final String USER = "postgres";
    static final String PASS = "samihadi120";
    static final String QUERY = "SELECT id, nom, email FROM spectateur";
    static Connection conn;
    public static void main(String[] args) {

        try {
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(QUERY);
            while (rs.next()) {
                System.out.print("ID: " + rs.getInt("id"));
                System.out.print(", nom: " + rs.getString("nom"));
                System.out.print(", email: " + rs.getString("email"));
                System.out.println();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

Spectateur sp = new Spectateur("sami","hadi@");
        Film film4 = new Film( "qq", "Action", 90);
        Film film5 = new Film( "bbB", "Action", 90);
        System.out.println(film4.getId());
        Film film1 = new Film( "Vikings", "Action", 90);
        Film film2 = new Film( "dead pool", "Action", 90);
        Seance seance2 = new Seance(film4, LocalTime.of(10, 30), "Salle 1", 100);
        Seance seance5 = new Seance(film5,LocalTime.of(10, 30), "Salle 1",22);
        Reservation rs1= new Reservation(1,true,seance2,sp);
//        Ticket ticket = new Ticket(12,rs1,"cach");

        if(rs1.addReservation(conn)) {
            System.out.println("👌");

        }else {
            System.out.println("😒");
        }

//        if(film5.addFilm(conn)) {
//            System.out.println("👌");
//            System.out.println(film5.getId());
//        }else {
//            System.out.println("😒");
//        }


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
