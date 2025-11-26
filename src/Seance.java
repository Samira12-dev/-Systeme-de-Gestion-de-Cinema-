import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Seance {
    private int id;
    private static int counter=1;
    private Film film;
    private LocalTime horaire;
    private String salle;
    private int maxCapacity;
     private List<Spectateur> spectateurs = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    public Seance(Film film, LocalTime horaire,String salle, int maxCapacity) {
        this.id = counter++;
        this.film = film;
        this.horaire = horaire;
        this.salle = salle;
        this.maxCapacity = maxCapacity;
        film.addSeance(this);
    }

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film films) {
        this.film = films;
    }

    public LocalTime getHoraire() {
        return horaire;
    }

    public void setHoraire(LocalTime horaire) {
        this.horaire = horaire;
    }

    public String getSalle() {
        return salle;
    }

    public void setSalle(String salle) {
        this.salle = salle;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
    public void addSpectateur(Spectateur sp){
        if(spectateurs.size()<maxCapacity){
            spectateurs.add(sp);
        }else {
            System.out.println("La salle est pleine !");
        }
    }
    public void addReservation(Reservation reserv){
        reservations.add(reserv);
    }

    public void afficher() {
        System.out.println("Séance ID : " + id);
        film.afficher();
        System.out.println("Salle     : " + salle);
        System.out.println("Horaire   : " + horaire);
        System.out.println("Capacité  : " + maxCapacity);
    }


    @Override
    public String toString() {
        return "Seance{" +
                "films=" + film +
                "title "+ film.getTitle()+
                "category "+film.getCategory()+
                "duree "+film.getDuree()+
                ", horaire=" + horaire +
                ", salle='" + salle + '\'' +
                ", maxCapacity=" + maxCapacity +
                '}';
    }
}