package ui;

import java.util.*;
import model.*;
import repository.Databaze;
import service.*;

public class Menu {

    private Scanner sc = new Scanner(System.in);
    private Databaze db;
    private ZamestnanecService service;
    private FileService fileService;

    public Menu(Databaze db, ZamestnanecService service) {
        this.db = db;
        this.service = service;
        this.fileService = new FileService(db);
    }

    public void start() {
        while (true) {
            System.out.println("\n1 Pridat zamestnance");
            System.out.println("2 Pridat spolupraci");
            System.out.println("3 Odebrat zamestnance");
            System.out.println("4 Vyhledat zamestnance");
            System.out.println("5 Dovednost");
            System.out.println("6 Vypis zamestnancu podle abecedy");
            System.out.println("7 Vypis statistiky");
            System.out.println("8 Vypis poctu zamestnancu ve skupinach");
            System.out.println("9 Ulozit do souboru");
            System.out.println("10 Nacist ze souboru");
            System.out.println("11 Konec");

            int v = sc.nextInt();

            switch (v) {
                case 1 -> pridat();
                case 2 -> spoluprace();
                case 3 -> odeber();
                case 4 -> vyhledej();
                case 5 -> dovednost();
                case 6 -> vypisAbecednePodleSkupin();
                case 7 -> new StatistikyService(db).vypisStatistiky();
                case 8 -> vypisPocetVeSkupinach();
                case 9 -> fileService.ulozDoSouboru("data.txt");
                case 10 -> fileService.nactiZeSouboru("data.txt");
                case 11 -> { return; }
            }
        }
    }

    private void pridat() {

        String t;
        while (true) {
            System.out.println("Typ A (Data Analytik) / B (Bezpecnostni specialista):");
            t = sc.next().toUpperCase();

            if (t.equals("A") || t.equals("B")) {
                break;
            } else {
                System.out.println("Zadej pouze A nebo B!");
            }
        }

        System.out.println("Jmeno:");
        String j = sc.next();

        System.out.println("Prijmeni:");
        String p = sc.next();

        int r;

        while (true) {
            System.out.println("Rok narozeni:");

            if (sc.hasNextInt()) {
                r = sc.nextInt();

                if (r > 1900 && r <= 2026) {
                    break;
                } else {
                    System.out.println("Zadej realisticky rok!");
                }

            } else {
                System.out.println("Zadej cislo!");
                sc.next(); 
            }
        }


        Zamestnanec z = service.vytvor(t, j, p, r);
        System.out.println("Vytvoren zamestnanec s ID: " + z.getId());
    }
    
    private void odeber() {
        System.out.println("Zadej ID zamestnance:");

        if (sc.hasNextInt()) {
            int id = sc.nextInt();
            service.odeberZamestnance(id);
        } else {
            System.out.println("Zadej cislo!");
            sc.next();
        }
    }

    private void spoluprace() {

        System.out.println("ID1:");
        int a = sc.nextInt();

        System.out.println("ID2:");
        int b = sc.nextInt();

        UrovenSpoluprace uroven;

        while (true) {
            System.out.println("Zadej úroveň spolupráce:");
            System.out.println("1 - Spatna");
            System.out.println("2 - Prumerna");
            System.out.println("3 - Dobra");

            if (sc.hasNextInt()) {
                int volba = sc.nextInt();

                switch (volba) {
                    case 1 -> {
                        uroven = UrovenSpoluprace.SPATNA;
                        break;
                    }
                    case 2 -> {
                        uroven = UrovenSpoluprace.PRUMERNA;
                        break;
                    }
                    case 3 -> {
                        uroven = UrovenSpoluprace.DOBRA;
                        break;
                    }
                    default -> {
                        System.out.println("Neplatna volba");
                        continue;
                    }
                }
                break;

            } else {
                System.out.println("Zadej cislo!");
                sc.next();
            }
        }

        service.pridejSpolupraci(a, b, uroven);

        System.out.println("Spoluprace pridana");
    }

    private void vyhledej() {

        System.out.println("Zadej ID zamestnance:");

        if (!sc.hasNextInt()) {
            System.out.println("Zadej cislo!");
            sc.next();
            return;
        }

        int id = sc.nextInt();
        Zamestnanec z = db.get(id);

        if (z == null) {
            System.out.println("Zamestnanec nenalezen");
            return;
        }

        System.out.println("\n--- DETAIL ZAMESTNANCE ---");
        System.out.println("ID: " + z.getId());
        System.out.println("Jmeno: " + z.getJmeno());
        System.out.println("Prijmení: " + z.getPrijmeni());
        System.out.println("Skupina: " + z.getTyp());
        System.out.println("Pocet spolupracovniku: " + z.getPocetSpolupracovniku());

        int spatna = 0, prumerna = 0, dobra = 0;

        for (Spoluprace s : z.getSpolupracovnici().values()) {
            switch (s.getUroven()) {
                case SPATNA -> spatna++;
                case PRUMERNA -> prumerna++;
                case DOBRA -> dobra++;
            }
        }

        System.out.println("\n--- STATISTIKY ---");
        System.out.println("Spatna: " + spatna);
        System.out.println("Prumerna: " + prumerna);
        System.out.println("Dobra: " + dobra);
    }

    private void dovednost() {
        System.out.println("ID:");
        int id = sc.nextInt();
        Zamestnanec z = db.get(id);
        if (z != null) {
            System.out.println(z.vykonejDovednost());
        }
    }
    
    public void vypisAbecednePodleSkupin() {
    	Map<TypZamestnance, List<Zamestnanec>> skupiny = new HashMap<>();

        for (Zamestnanec z : db.getAll()) {
            skupiny
                .computeIfAbsent(z.getTyp(), k -> new ArrayList<>())
                .add(z);
        }

        for (TypZamestnance typ : skupiny.keySet()) {
            System.out.println("=== " + typ + " ===");

            List<Zamestnanec> seznam = skupiny.get(typ);

            seznam.sort(Comparator.comparing(Zamestnanec::getPrijmeni));

            for (Zamestnanec z : seznam) {
            	System.out.println(z.getPrijmeni() + " " + z.getJmeno() + " (ID: " + z.getId() + ")");
            }

            System.out.println();
        }
    }
        
    public void vypisPocetVeSkupinach() {
    	Map<TypZamestnance, Integer> pocty = new HashMap<>();

        for (Zamestnanec z : db.getAll()) {
        	TypZamestnance typ = z.getTyp();
        	pocty.put(typ, pocty.getOrDefault(typ, 0) + 1);
        }

        for (TypZamestnance typ : pocty.keySet()) {
            System.out.println(typ + ": " + pocty.get(typ));
        }
    }
     
}