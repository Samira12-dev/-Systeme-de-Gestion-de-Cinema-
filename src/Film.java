import java.util.ArrayList;
import java.util.List;

public class Film {
    private int id;
    private  String title;
    private String category;
    private double duree;
    List<Seance> seances;

    public Film(double duree, String category, int id, String title,List<Seance> seances) {
        this.duree = duree;
        this.category = category;
        this.id = id;
        this.title = title;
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