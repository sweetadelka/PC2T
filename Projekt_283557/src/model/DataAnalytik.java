package model;

public class DataAnalytik extends Zamestnanec {

    public DataAnalytik(int id, String jmeno, String prijmeni, int rokNarozeni) {
        super(id, jmeno, prijmeni, rokNarozeni);
    }
    
    @Override
    public TypZamestnance getTyp() {
        return TypZamestnance.DATA_ANALYTIK;
    }

    @Override
    public String vykonejDovednost() {

        if (spolupracovnici.isEmpty()) {
            return "Nema zadne spolupracovniky";
        }

        Zamestnanec best = null;
        int max = -1;

        for (Spoluprace s : spolupracovnici.values()) {
            Zamestnanec kolega = s.getKolega();

            int common = 0;

            for (int id : spolupracovnici.keySet()) {
                if (kolega.getSpolupracovnici().containsKey(id)) {
                    common++;
                }
            }

            if (common > max) {
                max = common;
                best = kolega;
            }
        }

        if (best != null) {
            return "Nejvice spolecnych spolupracovniku ma s: "
                    + best.getJmeno() + " " + best.getPrijmeni()
                    + " (" + max + ")";
        }

        return "Nenalezen zadny vhodny kolega";
    }
}