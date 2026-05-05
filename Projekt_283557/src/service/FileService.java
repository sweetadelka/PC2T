package service;

import model.*;
import repository.Databaze;

import java.io.*;

public class FileService {

    private Databaze db;

    public FileService(Databaze db) {
        this.db = db;
    }

    public void ulozDoSouboru(String soubor) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(soubor))) {

            for (Zamestnanec z : db.getAll()) {
                pw.println(
                        z.getTyp().name() + ";" +
                        z.getId() + ";" +
                        z.getJmeno() + ";" +
                        z.getPrijmeni() + ";" +
                        z.getRokNarozeni() + ";"
                );
            }

            System.out.println("Ulozeno do souboru.");

        } catch (IOException e) {
            System.out.println("Chyba pri ukladani: " + e.getMessage());
        }
    }

    public void nactiZeSouboru(String soubor) {
        try (BufferedReader br = new BufferedReader(new FileReader(soubor))) {

            String radek;

            while ((radek = br.readLine()) != null) {
                String[] casti = radek.split(";");

                TypZamestnance typ = TypZamestnance.valueOf(casti[0]);
                int id = Integer.parseInt(casti[1]);
                String jmeno = casti[2];
                String prijmeni = casti[3];
                int rok = Integer.parseInt(casti[4]);

                Zamestnanec z;

                if (typ == TypZamestnance.DATA_ANALYTIK) {
                    z = new DataAnalytik(id, jmeno, prijmeni, rok);
                } else {
                    z = new BezpecnostniSpecialista(id, jmeno, prijmeni, rok);
                }

                db.pridej(z);
            }

            db.nastavNextIdPodleDat();

            System.out.println("Nacteno ze souboru.");

        } catch (IOException e) {
            System.out.println("Chyba pri nacitani: " + e.getMessage());
        }
    }
}