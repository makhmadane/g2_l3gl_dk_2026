/*public class GestionAssurance {
    public void afficherInfos(Assurance a){
        System.out.println("Prime = " + a.calulPrime());
        System.out.println(a);
    }
    public void afficherInfos(Assurance[] assurances){
        for (Assurance a : assurances){
            afficherInfos(a);
        }
    }

    public void afficherInfos(Assurance[] assurances, String typeFiltre){
        for (Assurance a : assurances){
            if(a.getTypeAssurance().equals(typeFiltre)){
                afficherInfos(a);
            }

        }
    }

    public void calculerChiffreAffaires(Assurance[] assurances){
        int somme = 0;
        for (Assurance a : assurances){
           somme += a.calulPrime();
        }
        System.out.println("Prime total = "+ somme);
    }
}
*/