package entity;

public class Assurance {
    protected int id;
   protected String nomClient;
   protected String numero;
   protected double montant;

   private static int compteur = 0;

    public Assurance() {
    }

    public Assurance(String nomClient, double montant) {
        this.nomClient = nomClient;
        this.montant = montant;
        numero = getGenerateNumero();
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public int getId() {
        return id;
    }

    public static void setCompteur(int compteur) {
        Assurance.compteur = compteur;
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

    public  double calulPrime(){
        return 0;
    }
    public  String getTypeAssurance(){
       return "Assurance";
    }

    public double calculCoutTotal(int a){

        return calulPrime()*a;
    }

    public static  int getCompteur() {
        return compteur;
    }


    @java.lang.Override
    public java.lang.String toString() {
        return "Assurance{" +
                "Id='" + id + '\'' +
                "nomClient='" + nomClient + '\'' +
                ", numero='" + numero + '\'' +
                ", montant=" + montant +
                '}';
    }
}
