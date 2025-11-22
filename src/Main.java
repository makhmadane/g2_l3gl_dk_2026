//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /*Personne personne = new Personne();
        personne.setNom("Diop");
        personne.setPrenom("Abdou");
        personne.setAge(60);
        System.out.println(personne);

        Personne personne2 = new Personne("Fall","Awa",60);

        System.out.println(personne2);*/

        System.out.println(Personne.compteur);

        Enseignant enseignant  = new Enseignant("Fall","Awa",30, "TW");

        System.out.println(enseignant);

    }

}