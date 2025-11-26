import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Seance {
    private Film film;
    private LocalTime horaire;
    private String salle;
    private int maxCapacity;
    List<Spectateur> spectateurs = new ArrayList<>();

    public Seance(String title,String category, double duree, Film film, LocalTime horaire, String salle, int maxCapacity) {
        super();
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
            System.out.println("Nom de l'enspectateur "+ Spectateur.getnom());

        }else {
            System.out.println("La salle est pleine !");
        }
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