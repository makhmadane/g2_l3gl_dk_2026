public abstract class Personne {

    //attributs
    protected String nom;
    protected String prenom;
    protected int age;

    static int compteur = 0;

    public Personne(String p1, String prenom) {
        this.setNom(nom);
        this.setPrenom(prenom);
        compteur++;
    }

    public Personne(String nom, String prenom, int age) {
        this(nom,prenom);
        this.setAge(age);
    }

    public Personne() {
        compteur++;
    }

    //Getters / Setters

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age <= 50){
            this.age = age;
        }else{
            System.out.println("Veuillez saisir l age de moin 50");
        }

    }
    public abstract void sePointer();


    //Methodes
    /*public void affiche() {
        System.out.println(nom + " " + prenom + " " + age);

    }*/

    @Override
    public String toString() {
        return
                "nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", age=" + age ;
    }
}
