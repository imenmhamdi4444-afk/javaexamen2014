package examen2014;

public class Test {

    public static void main(String[] args) {

        Personne p1 = new Personne(20, 170, "Ali");
        Personne p2 = new Personne(10, 120, "Sami");

        ConditionAge c = new ConditionAge(15);

        Attraction a1 = new Attraction("Roller Coaster", 5.0f, c);

        a1.utilise(p1); 
        a1.utilise(p2); 

        ParcAttraction parc = new ParcAttraction("Carthage Land", 5);

        parc.ajouteAttraction(a1);

        parc.affiche();
    }
}
