# CineMax — Manuale Tecnico e Architetturale

---

## Frontespizio

| | |
| :--- | :--- |
| **Titolo** | CineMax — Sistema di gestione e prenotazione cinematografica (CLI) |
| **Autori** | Daniele Paoli (761614), Edoardo Pigni (761118), Anes Khaia (760038) |
| **Corso** | Laboratorio Interdisciplinare A — Università degli Studi dell'Insubria (VA) |
| **Data** | 18 dicembre 2026 |
| **Versione documento** | 1.1 |

---

## Indice

1. [Panoramica architetturale](#1-panoramica-architetturale)
2. [Installazione](#2-installazione)
   - 2.1 [Requisiti di sistema](#21-requisiti-di-sistema)
   - 2.2 [Setup dell'ambiente di sviluppo e build](#22-setup-dellambiente-di-sviluppo-e-build)
   - 2.3 [Struttura del repository e del package](#23-struttura-del-repository-e-del-package)
3. [Esecuzione ed uso](#3-esecuzione-ed-uso)
   - 3.1 [Bootstrap e ciclo di vita dell'applicazione](#31-bootstrap-e-ciclo-di-vita-dellapplicazione)
   - 3.2 [Architettura, strutture dati, persistenza e algoritmi](#32-architettura-strutture-dati-persistenza-e-algoritmi)
     - 3.2.1 [Pattern architetturale e classi del dominio](#321-pattern-architetturale-e-classi-del-dominio)
     - 3.2.2 [Strutture dati e gestione temporale](#322-strutture-dati-e-gestione-temporale)
     - 3.2.3 [Persistenza su file (CSV e serializzazione binaria)](#323-persistenza-su-file-csv-e-serializzazione-binaria)
     - 3.2.4 [Sicurezza e autenticazione (SHA-256)](#324-sicurezza-e-autenticazione-sha-256)
     - 3.2.5 [Scelte algoritmiche e snippet significativi](#325-scelte-algoritmiche-e-snippet-significativi)
     - 3.2.6 [Documentazione JavaDoc](#326-documentazione-javadoc)
4. [Data set di test](#4-data-set-di-test)
5. [Limiti della soluzione sviluppata](#5-limiti-della-soluzione-sviluppata)
6. [Sitografia / Bibliografia](#6-sitografia--bibliografia)

---

## 1. Panoramica architetturale

**CineMax** è un'applicazione Java stand-alone con interfaccia testuale da terminale (**TUI / CLI**) progettata per gestire palinsesto e prenotazioni di un cinema monosala da **200 posti**. L'architettura separa nettamente il livello di presentazione (`CineMax`), il livello di accesso ai dati e logica di business (`GestoreDati`) e i modelli del dominio (`Utente`, `Proiezione`, `Prenotazione`). Il software non utilizza librerie esterne di terze parti e si appoggia integralmente alla libreria standard **Java SE 17+**.

---

## 2. Installazione

### 2.1 Requisiti di sistema

- **Ambiente di esecuzione e compilazione:** Java Development Kit (**JDK**) versione **17 o superiore** (richiesto per `java.time`, `java.security.MessageDigest`, `java.nio.charset.StandardCharsets` e `java.io.Serializable`).
- **Spazio su disco:** inferiore a 20 MB per sorgenti, eseguibile `.jar`, documentazione JavaDoc e file dati; lo spazio cresce linearmente con il numero di prenotazioni registrate.
- **Memoria RAM:** footprint ridotto (~50–100 MB), gestito automaticamente dal Garbage Collector della JVM.
- **Codifica caratteri:** IDE e terminale configurati in **UTF-8**.

### 2.2 Setup dell'ambiente di sviluppo e build

La compilazione, la creazione dell'archivio eseguibile `.jar` e la generazione della JavaDoc avvengono dalla **cartella radice del progetto** tramite i tool standard del JDK:

```bash
# 1. Compilazione dei sorgenti con codifica UTF-8 esplicita
javac -encoding UTF-8 -d out src/cinemax/*.java

# 2. Creazione dell'eseguibile CineMax.jar (Main-Class: cinemax.CineMax)
jar cfe bin/CineMax.jar cinemax.CineMax -C out .

# 3. Rigenerazione della documentazione JavaDoc in doc/javadoc/
javadoc -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -author -version -private -d doc/javadoc src/cinemax/*.java