public class Reservation {
 private  int id;
 private static int id_count=1;
 private int seatNumber;
 private boolean pay;
 private Seance seance;
 private Spectateur spectateur;

    public Reservation( int id, int seatNumber, boolean pay, Seance seance, Spectateur spectateur) {
        this.id = id_count++;
        this.seatNumber = seatNumber;
        this.pay = pay;
        this.seance = seance;
        this.spectateur = spectateur;

        seance.addReservation(this);
        spectateur.addReservation(this);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public boolean isPay() {
        return pay;
    }

    public void setPay(boolean pay) {
        this.pay = pay;
    }

    public Seance getSeance() {
        return seance;
    }

    public void setSeance(Seance seance) {
        this.seance = seance;
    }

    public Spectateur getSpectateur() {
        return spectateur;
    }

    public void setSpectateur(Spectateur spectateur) {
        this.spectateur = spectateur;
    }
    public void afficher() {
        System.out.println("Reservation ID: " + id);
        System.out.println("Siège        : " + seatNumber);
        System.out.println("Payé         : " + pay);
        spectateur.afficher();
        seance.afficher();
    }


}
