public class Enseignant extends Personne {

    private String matiere;

    public Enseignant(String nom, String prenom,int age, String matiere) {
        super(nom,prenom,age);
        this.matiere = matiere;

    }

    @Override
    public void sePointer() {
        System.out.println("Avec le code");
    }

    @Override
    public String toString() {
        return "Enseignant{" +
                super.toString() +
                "matiere='" + matiere + '\'' +
                '}';
    }
}
