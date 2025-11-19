package examen2014;

public class ConditionAge implements ConditionAcces {
    private int ageMin;

    public ConditionAge(int ageMin) {
        this.ageMin = ageMin;
    }

    public boolean accesPossible(Personne p) {
        return p.getage() >= ageMin;
    }
    
    @Override
    public String toString() {
        return "Age minimum = " + ageMin;
    }
}

