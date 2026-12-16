CREATE DATABASE IF NOT EXISTS lf08_trainer CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE lf08_trainer;

CREATE TABLE IF NOT EXISTS Kategorie (
    KategorieID INT PRIMARY KEY AUTO_INCREMENT,
    Bezeichnung VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS Lernkarte (
    KartenID INT PRIMARY KEY AUTO_INCREMENT,
    KategorieID INT NOT NULL,
    Frage TEXT NOT NULL,
    Antwort TEXT NOT NULL,
    Schwierigkeit VARCHAR(20) DEFAULT 'Mittel',
    Beherrscht BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (KategorieID) REFERENCES Kategorie(KategorieID) ON DELETE CASCADE
);

INSERT INTO Kategorie (Bezeichnung) VALUES
('Java Grundlagen & Kontrollstrukturen'),
('Arrays, ArrayList & String-Methoden'),
('OOP & Kapselung'),
('UML & ER-Diagramme'),
('Datenbanken & SQL');

INSERT INTO Lernkarte (KategorieID, Frage, Antwort, Schwierigkeit, Beherrscht) VALUES
-- KATEGORIE 1: Java Grundlagen & Kontrollstrukturen
(1, 'Welche Methode ist der Einstiegspunkt jedes ausführbaren Java-Programms?', 'public static void main(String[] args)', 'Leicht', FALSE),
(1, 'Welcher Unterschied besteht zwischen System.out.print() und System.out.println()?', 'println() fügt am Ende automatisch einen Zeilenumbruch ein, print() schreibt in derselben Zeile weiter.', 'Leicht', FALSE),
(1, 'Was ergibt in Java die Ganzzahl-Division 7 / 2?', '3 (da beide Operanden int sind, werden Nachkommastellen abgeschnitten, nicht gerundet).', 'LZK-Falle', FALSE),
(1, 'Welchen Operator nutzt man in Java für den Rest einer Ganzzahl-Division (Modulo)?', 'Den Prozent-Operator %, z. B. 7 % 2 ergibt 1.', 'Leicht', FALSE),
(1, 'Wofür steht das Schlüsselwort final vor einer Variablendeklaration?', 'Es macht die Variable zu einer Konstanten – ihr Wert kann nach der Zuweisung nicht mehr geändert werden.', 'Leicht', FALSE),
(1, 'Welcher primitive Datentyp speichert in Java Wahrheitswerte und welche Werte sind möglich?', 'boolean – mögliche Werte sind ausschließlich true und false.', 'Leicht', FALSE),
(1, 'Worin unterscheiden sich char und String in Java bei der Schreibweise?', 'char speichert ein einzelnes Zeichen in einfachen Anführungszeichen (''A''), String speichert Zeichenketten in doppelten Anführungszeichen ("Hallo").', 'Leicht', FALSE),
(1, 'Wie schreibt man Kommazahlen (double) im Java-Quellcode richtig?', 'Immer mit Punkt statt Komma, z. B. double preis = 19.99;', 'Leicht', FALSE),
(1, 'Was ist der Unterschied zwischen implizitem und explizitem Casting?', 'Implizit (z. B. int zu double) passiert automatisch ohne Datenverlust. Explizit (z. B. (int) 9.78) muss manuell angegeben werden und schneidet Nachkommastellen ab.', 'Mittel', FALSE),
(1, 'Wie wandelt man einen String "42" in einen echten int-Wert um (Parsing)?', 'Mit Integer.parseInt("42") (analog Double.parseDouble("14.99") für Kommazahlen).', 'Mittel', FALSE),
(1, 'Was ist die klassische Scanner-Falle in Java und wie löst man sie?', 'Nach nextInt() bleibt der Zeilenumbruch (\n) im Puffer, sodass ein direkt folgendes nextLine() übersprungen wird. Lösung: Ein leeres scanner.nextLine(); dazwischenschieben.', 'LZK-Falle', FALSE),
(1, 'Warum darf man zwei Strings in Java nicht mit == vergleichen?', '== vergleicht bei Objekten nur die Speicheradresse (Referenz). Den Textinhalt vergleicht man immer mit text1.equals(text2).', 'LZK-Falle', FALSE),
(1, 'Welche Bedeutung haben die logischen Operatoren &&, || und ! in Java?', '&& = logisches UND, || = logisches ODER, ! = logisches NICHT (Negation).', 'Leicht', FALSE),
(1, 'Wann nutzt man in Java eine switch-case-Anweisung statt vieler if-else-Blöcke?', 'Wenn eine Variable auf mehrere feste Einzelwerte (z. B. int, char, String, Enum) geprüft wird.', 'Leicht', FALSE),
(1, 'Was passiert in einem switch-Block, wenn man das Schlüsselwort break vergisst?', 'Fall-Through: Es werden auch alle nachfolgenden case-Blöcke ausgeführt, bis ein break oder das Ende des switch erreicht wird.', 'LZK-Falle', FALSE),
(1, 'Worin unterscheiden sich while-Schleife und do-while-Schleife?', 'while ist kopfgesteuert (läuft 0- bis n-mal). do-while ist fußgesteuert (läuft garantiert mindestens 1-mal, da die Bedingung erst am Ende geprüft wird).', 'Mittel', FALSE),
(1, 'Wann setzt man bevorzugt eine for-Schleife ein?', 'Wenn die Anzahl der Durchläufe vorab bekannt ist (z. B. Zählen von 0 bis array.length - 1).', 'Leicht', FALSE),
(1, 'Was bewirken break und continue innerhalb einer Schleife?', 'break beendet die gesamte Schleife sofort; continue bricht nur den aktuellen Durchlauf ab und springt direkt in die nächste Runde.', 'Mittel', FALSE),
(1, 'Wie schreibt man einzeilige und mehrzeilige Kommentare in Java?', 'Einzeilig mit // Kommentar, mehrzeilig mit /* Kommentar */.', 'Leicht', FALSE),

-- KATEGORIE 2: Arrays, ArrayList & String-Methoden
(2, 'Bei welchem Index beginnt in Java die Zählung in Arrays und ArrayLists?', 'Immer bei Index 0. Das letzte Element liegt bei Länge minus 1.', 'Leicht', FALSE),
(2, 'Was ist der Hauptunterschied zwischen einem Array und einer ArrayList?', 'Ein Array hat nach der Erstellung eine feste, unveränderliche Größe. Eine ArrayList wächst und schrumpft dynamisch.', 'Leicht', FALSE),
(2, 'Wie fragt man die Länge eines Arrays vs. die Anzahl der Elemente einer ArrayList ab?', 'Beim Array über das Attribut array.length (ohne Klammern), bei der ArrayList über die Methode liste.size() (mit Klammern).', 'LZK-Falle', FALSE),
(2, 'Warum schreibt man ArrayList<Integer> statt ArrayList<int>?', 'Generics in Java akzeptieren nur Referenztypen (Objekte), keine primitiven Datentypen – daher nutzt man Wrapper-Klassen wie Integer oder Double.', 'Mittel', FALSE),
(2, 'Wie fügt man einer ArrayList ein Element hinzu, liest es aus und löscht es wieder?', 'Hinzufügen mit .add(wert), Auslesen mit .get(index), Löschen mit .remove(index).', 'Leicht', FALSE),
(2, 'Was passiert, wenn man auf einen Index zugreift, der außerhalb der Array- oder ArrayList-Grenzen liegt?', 'Java wirft zur Laufzeit eine IndexOutOfBoundsException (bzw. ArrayIndexOutOfBoundsException).', 'Mittel', FALSE),
(2, 'Was bedeutet das Schlüsselwort void im Methodenkopf?', 'Die Methode gibt keinen Rückgabewert an den Aufrufer zurück (es wird kein return-Wert geliefert).', 'Leicht', FALSE),
(2, 'Was ist der Unterschied zwischen Parametern und Argumenten bei Methoden?', 'Parameter sind die Platzhalter-Variablen in der Methodendeklaration; Argumente sind die konkreten Werte, die beim Aufruf übergeben werden.', 'Mittel', FALSE),
(2, 'Warum muss man das Ergebnis von text.trim() in Java wieder einer Variable zuweisen?', 'Weil Strings in Java unveränderlich (immutable) sind – trim() erzeugt einen neuen String ohne Rand-Leerzeichen, verändert aber das Original nicht.', 'LZK-Falle', FALSE),
(2, 'Was bewirkt die String-Methode .substring(0, 4)?', 'Sie schneidet einen Teilstring vom Index 0 (inklusive) bis Index 4 (exklusive) heraus – also die ersten 4 Zeichen.', 'Mittel', FALSE),
(2, 'Was liefert text.indexOf("a"), wenn das Zeichen "a" im String nicht vorkommt?', 'Den Rückgabewert -1.', 'Mittel', FALSE),
(2, 'Welchen Rückgabetyp liefert die Methode satz.split(" ")?', 'Ein String-Array (String[]), das die einzelnen Teilwörter enthält.', 'Mittel', FALSE),

-- KATEGORIE 3: OOP & Kapselung
(3, 'Was ist der Unterschied zwischen einer Klasse und einem Objekt?', 'Die Klasse ist der Bauplan (definiert Attribute und Methoden). Das Objekt ist eine konkrete Instanz, die mit new aus diesem Bauplan im Speicher erzeugt wird.', 'Leicht', FALSE),
(3, 'Warum schützt man Attribute in einer Klasse mit dem Zugriffsmodifikator private?', 'Zur Datenkapselung (Information Hiding): Attribute können nicht unkontrolliert von außen überschrieben werden, sondern nur gezielt über Methoden.', 'Leicht', FALSE),
(3, 'Welche Aufgabe haben Getter- und Setter-Methoden?', 'Getter liefern den Wert eines privaten Attributs zurück; Setter setzen oder ändern ihn (oft inkl. Gültigkeitsprüfung).', 'Leicht', FALSE),
(3, 'Woran erkennt man einen Konstruktor in Java?', 'Er heißt exakt wie die Klasse, hat keinen Rückgabetyp (auch nicht void) und wird automatisch beim Erzeugen eines Objekts mit new aufgerufen.', 'Mittel', FALSE),
(3, 'Wofür verwendet man das Schlüsselwort this innerhalb einer Klasse?', 'Es verweist auf das aktuelle Objekt selbst (z. B. um bei Namensgleichheit im Konstruktor das Attribut this.name vom Parameter name zu unterscheiden).', 'Mittel', FALSE),
(3, 'Worin unterscheiden sich Instanzmethoden und statische Methoden (static)?', 'Instanzmethoden gehören zu einem konkreten Objekt und greifen auf dessen Attribute zu. Statische Methoden gehören zur Klasse und werden ohne Objekt über Klassenname.methode() aufgerufen.', 'Mittel', FALSE),
(3, 'Was bedeutet Konstruktor-Überladung (Overloading)?', 'Eine Klasse besitzt mehrere Konstruktoren mit demselben Namen, aber unterschiedlicher Parameterliste (Anzahl oder Datentypen der Parameter).', 'Mittel', FALSE),
(3, 'Welchen Java-Datentyp nutzt man modern für Datumsangaben wie Geburtstag oder Eintrittsdatum?', 'java.time.LocalDate (z. B. LocalDate.of(2026, 12, 16) oder LocalDate.now()).', 'Leicht', FALSE),
(3, 'Was besagt das DSGVO-Prinzip der Datenminimierung bei der Datenmodellierung?', 'Es dürfen nur diejenigen personenbezogenen Daten erhoben und gespeichert werden, die für den jeweiligen Zweck zwingend erforderlich sind.', 'Leicht', FALSE),

-- KATEGORIE 4: UML & ER-Diagramme
(4, 'In welche drei Bereiche ist eine Klasse im UML-Klassendiagramm unterteilt?', '1. Klassenname (oben), 2. Attribute (Mitte), 3. Operationen/Methoden (unten).', 'Leicht', FALSE),
(4, 'Welche Bedeutung haben die Sichtbarkeitssymbole +, -, # und ~ in UML?', '+ = public, - = private, # = protected, ~ = package.', 'Leicht', FALSE),
(4, 'Was zeigt ein UML-Use-Case-Diagramm (Anwendungsfalldiagramm)?', 'Das externe Verhalten eines Systems aus Sicht der Akteure: Wer (Akteur) nutzt welche Funktionen (Use Cases) innerhalb der Systemgrenze.', 'Leicht', FALSE),
(4, 'Was ist der Unterschied zwischen <<include>> und <<extend>> im Use-Case-Diagramm?', '<<include>> bedeutet, ein Teil-Use-Case wird immer zwingend mit ausgeführt. <<extend>> bedeutet eine optionale Erweiterung unter bestimmten Bedingungen.', 'LZK-Falle', FALSE),
(4, 'Wofür stehen Swimlanes (Schwimmbahnen) im UML-Aktivitätsdiagramm?', 'Sie ordnen Aktivitäten verschiedenen Verantwortlichen, Rollen oder Systemkomponenten zu.', 'Leicht', FALSE),
(4, 'Wie wird Parallelität (gleichzeitige Abläufe) im UML-Aktivitätsdiagramm dargestellt?', 'Durch einen dicken schwarzen Synchronisationsbalken: Fork (Aufteilung in parallele Stränge) und Join (Zusammenführung).', 'Mittel', FALSE),
(4, 'Welche Achsen hat ein UML-Sequenzdiagramm?', 'Horizontal stehen die beteiligten Objekte/Akteure (mit gestrichelter Lebenslinie nach unten); vertikal verläuft die Zeit von oben nach unten.', 'Leicht', FALSE),
(4, 'Wie unterscheiden sich synchrone Aufrufe und Rückgaben im UML-Sequenzdiagramm?', 'Synchrone Nachrichten sind durchgezogene Pfeile mit ausgefüllter Spitze; Rückgaben/Antworten sind gestrichelte Pfeile.', 'Mittel', FALSE),
(4, 'Wofür steht der schmale senkrechte Balken auf einer Lebenslinie im Sequenzdiagramm?', 'Aktivierungsbalken (Fokus der Kontrolle): Er zeigt den Zeitraum an, in dem das Objekt aktiv eine Operation ausführt.', 'Mittel', FALSE),
(4, 'Was sind Primärschlüssel (PK) und Fremdschlüssel (FK) im relationalen ER-Modell?', 'PK identifiziert jeden Datensatz einer Tabelle eindeutig. FK verweist auf den PK einer anderen Tabelle und stellt die Beziehung her.', 'Leicht', FALSE),
(4, 'Auf welcher Seite steht der Fremdschlüssel (FK) bei einer 1:n-Beziehung?', 'Immer auf der n-Seite (also in der Tabelle, die mehrfach vorkommen kann, z. B. BuchID als FK in der Tabelle Autor).', 'LZK-Falle', FALSE),
(4, 'Wie löst man eine m:n-Beziehung im relationalen Datenbankmodell auf?', 'Durch eine Zwischentabelle (Assoziationstabelle), die die Primärschlüssel beider Tabellen als Fremdschlüssel aufnimmt.', 'Mittel', FALSE),
(4, 'Was bedeutet die Min-Max-Notation (1,1) zu (0,n) zwischen Buch und Autor?', 'Ein Autor gehört zu genau einem Buch (min 1, max 1), und ein Buch kann null bis beliebig viele Autoren haben (min 0, max n).', 'Mittel', FALSE),

-- KATEGORIE 5: Datenbanken & SQL
(5, 'Wofür stehen die SQL-Teilsprachen DDL, DML und DCL?', 'DDL = Data Definition Language (CREATE, ALTER, DROP), DML = Data Manipulation Language (SELECT, INSERT, UPDATE, DELETE), DCL = Data Control Language (GRANT, REVOKE).', 'Mittel', FALSE),
(5, 'Welche vier Grundoperationen verbergen sich hinter dem Kürzel CRUD?', 'Create (INSERT), Read (SELECT), Update (UPDATE), Delete (DELETE).', 'Leicht', FALSE),
(5, 'Wie lautet die grundlegende Syntax zum Einfügen eines neuen Datensatzes in SQL?', 'INSERT INTO Tabellenname (Spalte1, Spalte2) VALUES (Wert1, Wert2);', 'Leicht', FALSE),
(5, 'Warum ist die WHERE-Klausel bei UPDATE und DELETE extrem wichtig?', 'Ohne WHERE-Bedingung werden alle Datensätze der gesamten Tabelle geändert bzw. unwiderruflich gelöscht.', 'LZK-Falle', FALSE),
(5, 'Welche Platzhalter nutzt man in SQL zusammen mit dem Operator LIKE?', '% steht für beliebig viele Zeichen (auch 0), _ steht für genau ein einzelnes Zeichen.', 'Mittel', FALSE),
(5, 'Wie prüft man in SQL richtig auf leere/fehlende Werte (NULL)?', 'Mit IS NULL bzw. IS NOT NULL – niemals mit = NULL oder <> NULL.', 'LZK-Falle', FALSE),
(5, 'Nenne die fünf wichtigsten SQL-Aggregatfunktionen.', 'COUNT() (Anzahl), SUM() (Summe), AVG() (Durchschnitt), MIN() (Minimum), MAX() (Maximum).', 'Leicht', FALSE),
(5, 'Was liefert die SQL-Funktion NOW()?', 'Das aktuelle Datum zusammen mit der aktuellen Uhrzeit des Datenbankservers.', 'Leicht', FALSE),
(5, 'Wie berechnet man in SQL die Differenz zwischen zwei Datumsangaben?', 'Mit DATEDIFF(Datumsteil, Anfangsdatum, Enddatum) bzw. DATEDIFF(Enddatum, Anfangsdatum) je nach Dialekt.', 'Mittel', FALSE),
(5, 'Was bewirkt der SQL-Operator UNION?', 'Er vereinigt die Ergebnismengen zweier SELECT-Abfragen untereinander und entfernt dabei doppelte Zeilen (UNION ALL behält Duplikate).', 'Mittel', FALSE),
(5, 'Wie legt man in SQL einen neuen Benutzer an und vergibt Rechte?', 'CREATE USER ''name''@''localhost'' IDENTIFIED BY ''passwort''; und Rechtevergabe mit GRANT SELECT, INSERT ON datenbank.* TO ''name''@''localhost'';', 'Mittel', FALSE),
(5, 'Mit welchem SQL-Befehl entzieht man einem Benutzer bereits vergebene Rechte wieder?', 'REVOKE Recht ON Datenbank.Objekt FROM Benutzer;', 'Mittel', FALSE),
(5, 'Was garantiert ein FOREIGN KEY Constraint (z. B. ON DELETE CASCADE)?', 'Referentielle Integrität: Es können keine ungültigen Fremdschlüssel eingetragen werden, und beim Löschen eines Eltern-Datensatzes werden zugehörige Kind-Datensätze mitgelöscht.', 'Mittel', FALSE),
(5, 'Was ist der Unterschied zwischen INNER JOIN und LEFT JOIN?', 'INNER JOIN liefert nur Datensätze mit Treffern in beiden Tabellen. LEFT JOIN liefert alle Datensätze der linken Tabelle, auch wenn rechts kein Partner existiert (dort steht dann NULL).', 'Mittel', FALSE),
(5, 'Wozu dienen PreparedStatements in Java (JDBC) statt normaler Statements?', 'Sie schützen zuverlässig vor SQL-Injection und übernehmen die typsichere Parameterübergabe (?).', 'Mittel', FALSE);
