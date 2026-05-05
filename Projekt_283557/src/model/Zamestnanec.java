package model;

import java.util.*;

public abstract class Zamestnanec {
    protected int id;
    protected String jmeno;
    protected String prijmeni;
    protected int rokNarozeni;

    protected Map<Integer, Spoluprace> spolupracovnici = new HashMap<>();

    public Zamestnanec(int id, String jmeno, String prijmeni, int rokNarozeni) {
        this.id = id;
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
        this.rokNarozeni = rokNarozeni;
    }

    public void pridejSpolupraci(Zamestnanec kolega, UrovenSpoluprace uroven) {
        spolupracovnici.put(kolega.id, new Spoluprace(kolega, uroven));
    }

    public void odeberSpolupraci(int id) {
        spolupracovnici.remove(id);
    }

    public int getPocetSpolupracovniku() {
        return spolupracovnici.size();
    }

    public Map<Integer, Spoluprace> getSpolupracovnici() {
        return spolupracovnici;
    }

    public int getId() { return id; }
    public String getJmeno() { return jmeno; }
    public String getPrijmeni() { return prijmeni; }
    public int getRokNarozeni() { return rokNarozeni; }

    public abstract String vykonejDovednost();
    
    public abstract TypZamestnance getTyp();
}