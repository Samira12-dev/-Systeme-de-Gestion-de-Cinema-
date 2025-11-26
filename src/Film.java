import java.util.ArrayList;
import java.util.List;

public class Film {
    private int id;
    private static int idcount=1;
    private  String title;
    private String category;
    private double duree;
    private List<Seance> seances;

    public Film(int id, String title, String category, double duree) {
        this.id = idcount++;
        this.title = title;
        this.category = category;
        this.duree = duree;
        this.seances = new ArrayList<>();
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDuree() {
        return duree;
    }

    public void setDuree(double duree) {
        this.duree = duree;
    }

    public List<Seance> getSeances() {
        return seances;
    }

    public void setSeances(List<Seance> seances) {
        this.seances = seances;
    }

    public void addSeance(Seance s){
        seances.add(s);

    }

    public void afficher() {
        System.out.println("Film ID   : " + id);
        System.out.println("Titre     : " + title);
        System.out.println("Catégorie : " + category);
        System.out.println("Durée     : " + duree + " min");
    }


    @Override
    public String toString() {
        return "Film{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", category='" + category + '\'' +
                ", duree=" + duree +
                '}';
    }
}