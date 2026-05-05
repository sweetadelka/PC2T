package Projekt;

import repository.*;
import service.*;
import ui.Menu;

public class Main {
    public static void main(String[] args) {

        Databaze db = new Databaze();
        SQLRepository sql = new SQLRepository();
        ZamestnanecService service = new ZamestnanecService(db);
        
        sql.vytvorTabulku();
        sql.nacti(db);
        
        new Menu(db, service).start();

        sql.uloz(db);
    }
}