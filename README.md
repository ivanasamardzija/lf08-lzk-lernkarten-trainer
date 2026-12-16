# LF_08 LZK-Lernkarten-Trainer (Java Swing + MariaDB)

Desktop-Anwendung zur Lernfeld-08-Prüfungsvorbereitung (Lernzielkontrolle / LZK) im Bereich Fachinformatik für Systemintegration (FISI). Die Anwendung verbindet eine eigene **Java-Swing-GUI** über **JDBC** mit einer **MariaDB-Datenbank** und unterstützt vollständiges **CRUD** (`CREATE`, `READ`, `UPDATE`, `DELETE`) sowie einen Zufallsfrage-Modus.

## Features & Buttons
- **CRUD über die GUI:**
  - **Add (`CREATE`):** Legt neue Lernkarten inklusive Kategorie, Schwierigkeit und Lernstatus in MariaDB an.
  - **Read / Suchen / Filtern:** Lädt Lernkarten aus der Datenbank, filtert nach Kategorie oder durchsucht Fragen und Antworten.
  - **Speichern (`UPDATE`):** Aktualisiert ausgewählte Lernkarten oder den Status *Beherrscht*.
  - **Remove (`DELETE`):** Löscht ausgewählte Lernkarten nach Sicherheitsabfrage aus der Datenbank.
- **Lernfunktionen:**
  - **Zufallsfrage:** Zieht eine noch nicht beherrschte Frage per SQL (`ORDER BY RAND() LIMIT 1`) und blendet die Antwort zunächst aus.
  - **Antwort ein/aus:** Blendet die Antwort zum Selbsttest ein oder aus.
  - **Felder leeren:** Setzt die Eingabefelder zurück.

## Datenbankstruktur (MariaDB)
Die Datenbank `lf08_trainer` nutzt zwei Tabellen in einer **1:n-Beziehung**:
- `kategorie` (`KategorieID`, `Bezeichnung`)
- `lernkarte` (`KartenID`, `KategorieID` [FK], `Frage`, `Antwort`, `Schwierigkeit`, `Beherrscht`)

## Projektstruktur
- `src/model.java` – Datenklasse mit gekapselten `private`-Attributen sowie `public` Gettern und Settern
- `src/db.java` – Datenbankverbindung per JDBC und SQL-CRUD-Methoden (`PreparedStatement`)
- `src/LernkartGUI.java` – Java-Swing-Benutzeroberfläche und Event-Handling
- `lib/` – MariaDB Connector/J (`.jar`)

## Einrichtung & Start
1. Datenbank `lf08_trainer` mit den Tabellen `kategorie` und `lernkarte` in MariaDB anlegen.
2. Zugangsdaten (`USER` / `PASS`) in `src/db.java` prüfen.
3. MariaDB-JDBC-Treiber in `lib/` ablegen und im Java-Projekt einbinden.
4. `src/LernkartGUI.java` ausführen.