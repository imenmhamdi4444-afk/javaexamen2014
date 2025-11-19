package examen2014;

public class ParcAttraction {
    private Attraction[] lesAttractions;
    private String nom;
    private int nb_attraction = 0;
    private int taille;

    public ParcAttraction(String nom, int taille) {
        this.nom = nom;
        this.taille = taille;
        lesAttractions = new Attraction[taille];
    }

    public void ajouteAttraction(Attraction a) {
        if (nb_attraction < taille) {
            lesAttractions[nb_attraction] = a;
            nb_attraction++;
        } else {
            System.out.println("Impossible d'ajouter : tableau plein !");
        }
    }

    public float getrecette() {
        float total = 0;
        for (int i = 0; i < nb_attraction; i++) {
            total += lesAttractions[i].getrecette();
        }
        return total;
    }

    public void affiche() {
        System.out.println("Parc : " + nom);
        for (int i = 0; i < nb_attraction; i++) {
            System.out.println("---- Attraction " + (i+1) + " ----");
            lesAttractions[i].affiche();
        }
        System.out.println("Recette totale du parc : " + getrecette() + " DT");
    }
}

