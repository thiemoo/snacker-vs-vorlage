# Datenbanken – Praktikum 4: JSnacker

Kleines Java-Konsolenprogramm, das per JDBC auf eine SQLite-Datenbank mit Snacks zugreift.
Praktikum im Modul Datenbanken, Wirtschaftsinformatik, HAW Landshut (WS 2026/27).

## Funktionen

```
a  = Alle Snacks anzeigen
is = Neuen Snack eingeben und speichern
x  = Beenden
```

Beim Einfügen werden vorher die vorhandenen Hersteller angezeigt.
Gibt man einen Hersteller ein, den es nicht gibt, lehnt die Datenbank den Eintrag ab (Foreign Key).

## Datenbank (`snack.db`)

- `Hersteller(Name)`
- `Snack(Name, Gewicht, Kalorien, UVP, hName)` – `hName` verweist auf `Hersteller`
- `Inhaltsstoff(Kuerzel, Bezeichnung)`
- `enthaelt(Kuerzel, sName, Menge)` – welcher Snack welche Inhaltsstoffe hat

## Starten

Voraussetzung: Java (JDK) und VS Code mit dem *Extension Pack for Java*.

1. Ordner in VS Code öffnen
2. `JSnacker.java` öffnen und auf ▶ Run klicken

Der SQLite-JDBC-Treiber liegt schon in `lib/`.
Ohne VS Code muss die JAR-Datei selbst in den Classpath.

## Umgesetzt mit

- Java, JDBC
- SQLite
- `PreparedStatement` mit `?`-Platzhaltern (`executeQuery` zum Lesen, `executeUpdate` zum Einfügen)
