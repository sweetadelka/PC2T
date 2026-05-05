package service;

import java.util.HashMap;
import java.util.Map;

import model.*;
import repository.Databaze;

public class StatistikyService {

    private Databaze db;

    public StatistikyService(Databaze db) {
        this.db = db;
    }

    public void vypisStatistiky() {
        Zamestnanec best = null;
        int max = 0;

        Map<UrovenSpoluprace, Integer> pocty = new HashMap<>();

        for (Zamestnanec z : db.getAll()) {

            if (z.getPocetSpolupracovniku() > max) {
                max = z.getPocetSpolupracovniku();
                best = z;
            }

            for (Spoluprace s : z.getSpolupracovnici().values()) {
                UrovenSpoluprace u = s.getUroven();
                pocty.put(u, pocty.getOrDefault(u, 0) + 1);
            }
        }

        UrovenSpoluprace nej = null;
        int maxPocet = 0;

        for (UrovenSpoluprace u : pocty.keySet()) {
            if (pocty.get(u) > maxPocet) {
                maxPocet = pocty.get(u);
                nej = u;
            }
        }

        System.out.println("=== Statistiky ===");

        if (nej != null) {
            System.out.println("Prevazujici kvalita spoluprace: " + nej);
        }

        if (best != null) {
            System.out.println("Nejvice vazeb ma: "
                    + best.getPrijmeni() + " " + best.getJmeno()
                    + " (" + max + " vazeb)");
        }
    }
}