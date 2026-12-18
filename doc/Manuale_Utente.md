# CineMax — Manuale Utente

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

1. [Panoramica di CineMax](#1-panoramica-di-cinemax)
2. [Installazione](#2-installazione)
   - 2.1 [Requisiti di sistema](#21-requisiti-di-sistema)
   - 2.2 [Setup dell'ambiente](#22-setup-dellambiente)
   - 2.3 [Installazione e struttura del progetto](#23-installazione-e-struttura-del-progetto)
3. [Esecuzione ed uso](#3-esecuzione-ed-uso)
   - 3.1 [Setup e lancio del programma](#31-setup-e-lancio-del-programma)
   - 3.2 [Uso delle funzionalità](#32-uso-delle-funzionalità)
     - 3.2.1 [Menu principale](#321-menu-principale)
     - 3.2.2 [Modalità Guest — Consultazione e ricerca proiezioni](#322-modalità-guest--consultazione-e-ricerca-proiezioni)
     - 3.2.3 [Registrazione di un nuovo Cliente](#323-registrazione-di-un-nuovo-cliente)
     - 3.2.4 [Accesso alla piattaforma (Login)](#324-accesso-alla-piattaforma-login)
     - 3.2.5 [Area Cliente — Prenotazione, consultazione, modifica e cancellazione](#325-area-cliente--prenotazione-consultazione-modifica-e-cancellazione)
     - 3.2.6 [Area Proiezionista — Gestione del palinsesto](#326-area-proiezionista--gestione-del-palinsesto)
     - 3.2.7 [Area Bigliettaio — Verifica e ricerca prenotazioni](#327-area-bigliettaio--verifica-e-ricerca-prenotazioni)
     - 3.2.8 [Uscita dal programma](#328-uscita-dal-programma)
4. [Data set di test](#4-data-set-di-test)
5. [Limiti della soluzione sviluppata](#5-limiti-della-soluzione-sviluppata)
6. [Sitografia / Bibliografia](#6-sitografia--bibliografia)

---

## 1. Panoramica di CineMax

**CineMax** è un'applicazione Java con interfaccia testuale da terminale (**TUI / CLI**) progettata per la gestione completa di un cinema monosala da **200 posti**. L'interazione avviene tramite menu numerati: l'utente digita la scelta desiderata da tastiera e conferma con **Invio**.

Il sistema gestisce quattro profili operativi distinti:

| Ruolo | Funzionalità principali |
| :--- | :--- |
| **Guest (Ospite)** | Consultazione rapida o multi-criterio del palinsesto futuro e dei posti disponibili, senza registrazione |
| **Cliente** | Prenotazione biglietti, consultazione storico personale, spostamento data con ricalcolo tariffa e cancellazione |
| **Proiezionista** | Inserimento (singolo o multi-data), modifica data/ora ed eliminazione proiezioni con controllo sovrapposizioni |
| **Bigliettaio** | Consultazione delle prenotazioni della data odierna e ricerca multi-criterio su tutto lo storico |

All'avvio, CineMax carica automaticamente il palinsesto da `data/proiezioni.csv`, ripristina utenti e prenotazioni salvati in precedenza e, al primo avvio, genera gli account predefiniti del personale.

---

## 2. Installazione

### 2.1 Requisiti di sistema

| Requisito | Dettaglio |
| :--- | :--- |
| **Sistema operativo** | Windows 10/11, macOS o Linux |
| **Java** | **Java Development Kit (JDK) 17 o superiore** |
| **Terminale** | Terminale configurato con codifica **UTF-8** (per visualizzare correttamente accenti e simbolo `€`) |
| **Spazio su disco** | Circa 20 MB (inclusi sorgenti, eseguibile `.jar`, documentazione e file dati) |
| **Memoria RAM** | Almeno 256 MB liberi |
| **Connessione Internet** | Non richiesta per l'esecuzione del programma |

### 2.2 Setup dell'ambiente

1. Scaricare e installare **JDK 17 LTS** (o superiore) da [Adoptium (Eclipse Temurin)](https://adoptium.net/) oppure dal sito ufficiale Oracle.
2. Verificare la corretta installazione aprendo un terminale e digitando:

   ```bash
   java -version