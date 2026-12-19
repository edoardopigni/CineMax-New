CineMax - Sistema di Gestione e Prenotazione Cinematografica (CLI)
Laboratorio Interdisciplinare A - Universita' degli Studi dell'Insubria

REQUISITI
- Java Development Kit (JDK) 17 o superiore
- Terminale configurato con codifica UTF-8

STRUTTURA DEL PROGETTO
- src/cinemax/ : codice sorgente Java
- bin/         : eseguibile CineMax.jar
- data/        : file proiezioni.csv, utenti.dat e prenotazioni.dat
- doc/         : Manuale Utente (.pdf), Manuale Tecnico (.pdf) e JavaDoc
- lib/         : eventuali librerie esterne (nessuna richiesta)

INSTALLAZIONE
1. Clonare il repository oppure estrarre l'archivio del progetto in una cartella locale:
   git clone https://github.com/edoardopigni/CineMax-New.git
2. Aprire un terminale e posizionarsi nella cartella radice del progetto (CineMax-New).

COMPILAZIONE (dalla cartella radice del progetto)
  javac -encoding UTF-8 -d out src/cinemax/*.java
  jar cfe bin/CineMax.jar cinemax.CineMax -C out .

ESECUZIONE (dalla cartella radice del progetto)
  java -jar bin/CineMax.jar

(Importante: eseguire sempre il comando dalla cartella radice, in modo che
l'applicazione trovi correttamente i file dati nella sottocartella data/.)

CREDENZIALI DI TEST PRECARICATE
- Proiezionisti: proiezionista1 / pass123 , proiezionista2 / pass123
- Bigliettai:    bigliettaio1..5 / pass1230