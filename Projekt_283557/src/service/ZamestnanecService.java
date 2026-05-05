package service;

import model.*;
import repository.Databaze;

public class ZamestnanecService {

    private Databaze db;

    public ZamestnanecService(Databaze db) {
        this.db = db;
    }

    public Zamestnanec vytvor(String typ, String jmeno, String prijmeni, int rok) {
        int id = db.generujId();

        TypZamestnance t = typ.equalsIgnoreCase("A")
                ? TypZamestnance.DATA_ANALYTIK
                : TypZamestnance.BEZPECNOSTNI_SPECIALISTA;

        Zamestnanec z;

        if (t == TypZamestnance.DATA_ANALYTIK) {
            z = new DataAnalytik(id, jmeno, prijmeni, rok);
        } else {
            z = new BezpecnostniSpecialista(id, jmeno, prijmeni, rok);
        }

        db.pridej(z);
        return z;
    }

    public void pridejSpolupraci(int id1, int id2, UrovenSpoluprace uroven) {
        Zamestnanec a = db.get(id1);
        Zamestnanec b = db.get(id2);

        if (a != null && b != null) {
            a.pridejSpolupraci(b, uroven);
            b.pridejSpolupraci(a, uroven);
        }
    }
    
    public void odeberZamestnance(int id) {
        Zamestnanec z = db.get(id);

        if (z == null) {
            System.out.println("Zamestnanec neexistuje");
            return;
        }

        for (Zamestnanec ostatni : db.getAll()) {
            ostatni.odeberSpolupraci(id);
        }

        db.odeber(id);

        System.out.println("Zamestnanec odstranen");
    }
}