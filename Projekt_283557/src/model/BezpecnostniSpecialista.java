package model;

public class BezpecnostniSpecialista extends Zamestnanec {

    public BezpecnostniSpecialista(int id, String jmeno, String prijmeni, int rokNarozeni) {
        super(id, jmeno, prijmeni, rokNarozeni);
    }
    
    @Override
    public TypZamestnance getTyp() {
        return TypZamestnance.BEZPECNOSTNI_SPECIALISTA;
    }

    @Override
    public String vykonejDovednost() {

        if (spolupracovnici.isEmpty()) {
            return "Nema zadne spolupracovniky";
        }

        int sum = 0;

        for (Spoluprace s : spolupracovnici.values()) {
            switch (s.getUroven()) {
                case SPATNA -> sum += 3;
                case PRUMERNA -> sum += 2;
                case DOBRA -> sum += 1;
            }
        }

        double prumer = (double) sum / spolupracovnici.size();
        double score = spolupracovnici.size() * prumer;

        return "Pocet spolupracovniku: " + spolupracovnici.size() + "\n" +
               "Prumerna rizikovost: " + prumer + "\n" +
               "Rizikove skore: " + score;
    }
}