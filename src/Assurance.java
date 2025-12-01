public abstract class  Assurance {

   protected String nomClient;
   protected String numero;
   protected double montant;

   private static int compteur = 0;

    public Assurance(String nomClient, double montant) {
        this.nomClient = nomClient;
        this.montant = montant;
        numero = getGenerateNumero();
    }

    public String getNomClient() {
        return nomClient;
    }

    public double getMontant() {
        return montant;
    }

    public String getNumero() {
        return numero;
    }

    private String getGenerateNumero() {
        return String.format("ASS%04d", compteur++);
    }

    public abstract double calulPrime();
    public abstract String getTypeAssurance();

    public double calculCoutTotal(int a){

        return calulPrime()*a;
    }

    public static  int getCompteur() {
        return compteur;
    }


    @java.lang.Override
    public java.lang.String toString() {
        return "Assurance{" +
                "nomClient='" + nomClient + '\'' +
                ", numero='" + numero + '\'' +
                ", montant=" + montant +
                '}';
    }
}
