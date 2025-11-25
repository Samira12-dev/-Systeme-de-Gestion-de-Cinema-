public class Ticket {
private int numeroTicket;
private double prix;
private Spectateur spectateur;
private Seance seance;

public Ticket(int numeroTicket,double prix,Spectateur spectateur,Seance seance){
    this.numeroTicket = numeroTicket;
    this.prix = prix;
    this.spectateur = spectateur;
    this.seance = seance;

}

    public int getNumeroTicket() {
        return numeroTicket;
    }

    public void setNumeroTicket(int numeroTicket) {
        this.numeroTicket = numeroTicket;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public Spectateur getSpectateur() {
        return spectateur;
    }

    public void setSpectateur(Spectateur spectateur) {
        this.spectateur = spectateur;
    }

    public Seance getSeance() {
        return seance;
    }

    public void setSeance(Seance seance) {
        this.seance = seance;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "numeroTicket=" + numeroTicket +
                ", prix=" + prix +
                ", spectateur=" + spectateur +
                ", seance=" + seance +
                '}';
    }
}
