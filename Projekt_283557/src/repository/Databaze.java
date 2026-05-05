package repository;

import model.Zamestnanec;
import java.util.*;

public class Databaze {
    private Map<Integer, Zamestnanec> data = new HashMap<>();
    private int nextId = 1;
    
    public void nastavNextIdPodleDat() {
        int max = 0;

        for (Zamestnanec z : data.values()) {
            if (z.getId() > max) {
                max = z.getId();
            }
        }

        nextId = max + 1;
    }

    public int generujId() {
        return nextId++;
    }

    public void pridej(Zamestnanec z) {
        data.put(z.getId(), z);
    }

    public Zamestnanec get(int id) {
        return data.get(id);
    }

    public void odeber(int id) {
        data.remove(id);
    }

    public Collection<Zamestnanec> getAll() {
        return data.values();
    }
}