//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        GestionAssurance gestionAssurance = new GestionAssurance();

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

        gestionAssurance.afficherInfos(assurances,AssuranceEnum.Auto.label);





    }
}