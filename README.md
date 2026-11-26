# Projekt – Evidence zaměstnanců a jejich spolupráce

**Předmět:** BPC-PC2T
**Projekt:** Projekt_283557  
**Autor:** Adéla Svobodová (283557)

---

## 1. Popis projektu

Projekt představuje konzolovou aplikaci pro evidenci zaměstnanců a správu jejich vzájemných pracovních spoluprací. Je vytvořen v programovacím jazyce Java a využívá objektově orientovaný přístup.

Aplikace umožňuje evidovat dva typy zaměstnanců – datové analytiky a bezpečnostní specialisty. U jednotlivých zaměstnanců lze spravovat osobní údaje, evidovat spolupracovníky a nastavovat úroveň jejich vzájemné spolupráce.

Součástí projektu je také vyhledávání zaměstnanců, výpisy a statistiky, vyhodnocování specifických dovedností jednotlivých typů zaměstnanců a ukládání dat do databáze SQLite nebo textového souboru.

## 2. Použité technologie

- **Java 21** – hlavní programovací jazyk.
- **SQLite** – relační databáze pro ukládání údajů o zaměstnancích.
- **JDBC** – komunikace mezi Java aplikací a databází.
- **SQLite JDBC Driver** – ovladač pro připojení k databázi SQLite.
- **Eclipse IDE** – vývojové prostředí použité při tvorbě projektu.

## 3. Struktura projektu

Projekt je rozdělen do několika balíčků podle jejich odpovědnosti:

- `src/model/` – datové modely zaměstnanců, spolupráce a výčtové typy.
- `src/repository/` – správa dat a komunikace s databází.
- `src/service/` – aplikační logika, správa zaměstnanců, práce se soubory a statistiky.
- `src/ui/` – uživatelské rozhraní a konzolové menu.
- `src/Projekt/` – hlavní vstupní bod aplikace (`Main.java`).
- `data.db` – SQLite databáze.
- `data.txt` – textový soubor pro ukládání zaměstnanců.

## 4. Datový model

Základním modelem aplikace je abstraktní třída `Zamestnanec`, která obsahuje společné vlastnosti všech zaměstnanců:

- ID zaměstnance.
- Jméno a příjmení.
- Rok narození.
- Seznam spolupracovníků.

Třída `Zamestnanec` je rozšířena o dvě konkrétní implementace:

- **DataAnalytik** – vyhodnocuje spolupracovníka, se kterým má nejvíce společných spolupracovníků.
- **BezpecnostniSpecialista** – vyhodnocuje průměrnou rizikovost spolupráce a celkové rizikové skóre.

Další součásti datového modelu:

- `Spoluprace` – reprezentuje vztah mezi dvěma zaměstnanci a jeho úroveň.
- `TypZamestnance` – určuje typ zaměstnance.
- `UrovenSpoluprace` – definuje kvalitu spolupráce.

Úroveň spolupráce může nabývat tří hodnot:

- `SPATNA` – špatná spolupráce.
- `PRUMERNA` – průměrná spolupráce.
- `DOBRA` – dobrá spolupráce.

## 5. Správa zaměstnanců a spolupráce

Aplikace umožňuje provádět následující operace:

- Přidávání nových zaměstnanců.
- Rozdělení zaměstnanců do dvou skupin podle jejich typu.
- Automatické generování unikátního ID.
- Vyhledávání zaměstnanců podle ID.
- Zobrazení detailních informací o zaměstnanci.
- Odstraňování zaměstnanců včetně jejich vazeb na ostatní zaměstnance.
- Přidávání vzájemných spoluprací mezi zaměstnanci.
- Nastavení úrovně spolupráce.

Správu zaměstnanců a jejich vztahů zajišťuje především třída `ZamestnanecService`.

Vzájemné spolupráce jsou uchovávány pomocí kolekce `HashMap`, kde je klíčem ID spolupracovníka a hodnotou objekt reprezentující konkrétní spolupráci.

## 6. Statistiky a vyhodnocování

Projekt obsahuje několik funkcí pro analýzu evidovaných zaměstnanců a jejich spoluprací.

**Statistiky (`StatistikyService`)**

- Zjištění zaměstnance s největším počtem spoluprací.
- Vyhodnocení nejčastější úrovně spolupráce.

**Dovednosti zaměstnanců**

Každý typ zaměstnance má vlastní implementaci metody `vykonejDovednost()`.

- **DataAnalytik:** vyhledává spolupracovníka s největším počtem společných spolupracovníků.
- **BezpecnostniSpecialista:** vypočítává průměrnou rizikovost spoluprací a výsledné rizikové skóre.

**Další výpisy**

- Abecední výpis zaměstnanců rozdělených podle typu.
- Výpis počtu zaměstnanců v jednotlivých skupinách.
- Zobrazení počtu a rozdělení spoluprací podle jejich úrovně.

## 7. Ukládání a načítání dat

Projekt využívá dva způsoby ukládání údajů o zaměstnancích.

**SQLite databáze (`SQLRepository`)**

- Vytvoření databázové tabulky `zamestnanec`.
- Načítání zaměstnanců při spuštění aplikace.
- Ukládání zaměstnanců do databáze při ukončení aplikace.
- Využití JDBC a `PreparedStatement` pro práci s SQL dotazy.
- Obnovení číselné řady ID podle již uložených zaměstnanců.

**Textový soubor (`FileService`)**

- Ukládání zaměstnanců do souboru `data.txt`.
- Načítání zaměstnanců ze souboru.
- Ukládání údajů ve strukturovaném textovém formátu s oddělovačem `;`.

Textový soubor obsahuje typ zaměstnance, ID, jméno, příjmení a rok narození.

## 8. Uživatelské rozhraní

Ovládání aplikace probíhá prostřednictvím konzolového menu implementovaného ve třídě `Menu`.

Menu nabízí následující možnosti:

1. Přidat zaměstnance.
2. Přidat spolupráci.
3. Odebrat zaměstnance.
4. Vyhledat zaměstnance.
5. Zobrazit dovednost zaměstnance.
6. Vypsat zaměstnance podle abecedy.
7. Vypsat statistiky.
8. Vypsat počet zaměstnanců ve skupinách.
9. Uložit data do souboru.
10. Načíst data ze souboru.
11. Ukončit aplikaci.

Při zadávání některých údajů aplikace kontroluje platnost vstupů, například typ zaměstnance, rok narození nebo úroveň spolupráce.

## 9. Objektově orientovaný návrh

Při implementaci projektu byly využity základní principy objektově orientovaného programování:

- **Zapouzdření** – práce s atributy prostřednictvím metod tříd.
- **Dědičnost** – specializované třídy `DataAnalytik` a `BezpecnostniSpecialista` dědí ze společné abstraktní třídy `Zamestnanec`.
- **Abstrakce** – abstraktní třída definuje společné vlastnosti a metody zaměstnanců.
- **Polymorfismus** – jednotlivé typy zaměstnanců implementují vlastní podobu metod `vykonejDovednost()` a `getTyp()`.

Projekt dále využívá kolekce Java Collections Framework, především `HashMap`, `List` a `Collection`, pro správu a organizaci dat.

## 10. Spuštění projektu

Projekt je vytvořen pro Java 21 a lze jej otevřít například ve vývojovém prostředí Eclipse IDE.

Pro správné spuštění je potřeba:

1. Nainstalovat JDK 21.
2. Otevřít projekt `Projekt_283557` v Eclipse IDE.
3. Přidat knihovnu SQLite JDBC Driver do Build Path projektu.
4. Spustit hlavní třídu `Projekt.Main`.

Hlavní vstupní bod aplikace:

`src/Projekt/Main.java`

Při spuštění aplikace se vytvoří databázová tabulka, načtou se dostupná data z SQLite databáze a následně se zobrazí hlavní konzolové menu.

Při ukončení aplikace se aktuální evidence zaměstnanců uloží do databáze.

## 11. Autor

**Adéla Svobodová (283557)**  
VUT v Brně
Předmět BPC-PC2T

---

Projekt byl vytvořen v rámci školní výuky programování v jazyce Java. Zaměřuje se na praktické využití objektově orientovaného programování, dědičnosti, polymorfismu, kolekcí, práce se soubory a propojení Java aplikace s databází SQLite.
