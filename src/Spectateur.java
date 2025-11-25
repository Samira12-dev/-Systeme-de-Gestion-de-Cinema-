
    public class Spectateur {
        private int idSpectateur;
        private String nom;
        private String email;

        public Spectateur(int idSpectateur, String nom, String email){
        this.idSpectateur = idSpectateur;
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

        @Override
        public String toString() {
            return "Spectateur{" +
                    "idSpectateur=" + idSpectateur +
                    ", nom='" + nom + '\'' +
                    ", email='" + email + '\'' +
                    '}';
        }
    }
