import entity.Assurance;
import repository.IAssuranceRepository;
import repository.implement.AssuranceRepository;
import repository.implement.AssuranceRepositoryNosql;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        IAssuranceRepository assuranceRepository = new AssuranceRepositoryNosql();
        //assuranceRepository.insert(new Assurance("FALL", 100000));
        //System.out.println( assuranceRepository.findById(6));
        // assuranceRepository.findAll().forEach(System.out::println);
        Assurance assurance =  assuranceRepository.findById(2);
        assurance.setNomClient("DIOUF");
        assurance.setMontant(200000);
        assuranceRepository.update(assurance);
     /*   GestionAssurance gestionAssurance = new GestionAssurance();

        Assurance assuranceAuto = new AssuranceAuto(
                "Modou DIOP",200000,"AK123DK", 5, 10);
        AssuranceAuto assuranceAuto2 = new AssuranceAuto(
                "Modou DIOP",100000,"AK143DK", 10, 10);

        AssuranceHabitat assuranceHabitat = new AssuranceHabitat(
                "Ndeye DIOP",300000,"DAKAR", 500, true);
        AssuranceHabitat assuranceHabitat2 = new AssuranceHabitat(
                "Awa DIOP",400000,"THIES", 200, false);

        Assurance[]  assurances = new Assurance[Assurance.getCompteur()];
        assurances[0] = assuranceAuto;
        assurances[1] = assuranceAuto2;
        assurances[2] = assuranceHabitat;
        assurances[3] = assuranceHabitat2;

        gestionAssurance.afficherInfos(assurances, AssuranceEnum.Auto.label);*/





    }
}