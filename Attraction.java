package examen2014;

public class Attraction {
    private String nom;
    private float cout;
    private ConditionAge condAge;
    private int nbPersonnes = 0;
    private float recette = 0;

    public Attraction(String nom, float cout, ConditionAge condAge) {
        this.nom = nom;
        this.cout = cout;
        this.condAge = condAge;
    }
    public float getrecette() {
        return recette;
    }

    public String getnom() {
        return nom;
    }

    public void affiche() {
        System.out.println("Nom : " + nom);
        System.out.println("Coût : " + cout + " DT");
        System.out.println("Condition Age Min : " + condAge);
        System.out.println("Nombre personnes : " + nbPersonnes);
        System.out.println("Recette : " + recette + " DT");
    }


    public void utilise(Personne p) {
        if (condAge.accesPossible(p)) {
            nbPersonnes++;
            recette += cout;
        } else {
            System.out.println("Accès refusé : condition non respectée !");
        }
    }

   
}

