import java.util.ArrayList;
import java.util.List;

public class Spectateur {
    private int idSpectateur;
    private static int idcounter=1;
    private String nom;
    private String email;
    private List<Reservation> reservations = new ArrayList<>();

public Spectateur(int idSpectateur, String nom, String email) {
        this.idSpectateur = idcounter++;
        this.nom = nom;
        this.email = email;
    }


    public int getIdSpectateur() {
        return idSpectateur;
    }

    public void setIdSpectateur(int idSpectateur) {
        this.idSpectateur = idSpectateur;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;

    }
    public List<Reservation> getReservations() {
        return reservations;
    }

    public  void addReservation(Reservation reserv){
        reservations.add(reserv);
    }
    public void afficher() {
        System.out.println("Spectateur ID: " + idSpectateur);
        System.out.println("Nom        : " + nom);
        System.out.println("Email      : " + email);
    }


    @Override
    public String toString() {
        return "Spectateur{" +
                "idSpectateur=" + idSpectateur +
                ", nom='" + nom + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}