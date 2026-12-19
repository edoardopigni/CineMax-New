/*
 * Progetto CineMax - Laboratorio Interdisciplinare A
 * Autori:
 * - Daniele Paoli, Matricola: 761614, Sede: VA
 * - Edoardo Pigni, Matricola: 761118, Sede: VA
 * - Anes Khaia, Matricola: 760038, Sede: VA
 */
package cinemax;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.UUID;

/**
 * Rappresenta la prenotazione di biglietti effettuata da un Cliente per una specifica Proiezione.
 * @author Daniele Paoli
 * @author Edoardo Pigni
 * @author Anes Khaia
 * @version 1.1
 */
public class Prenotazione implements Serializable {

    /** <code>serialVersionUID</code> identifica la versione della classe per la serializzazione. */
    private static final long serialVersionUID = 2L;

    /** <code>FORMATTER</code> definisce il formato testuale standard per data e ora. */
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    /** <code>codicePrenotazione</code> memorizza il codice alfanumerico univoco della prenotazione. */
    private String codicePrenotazione;

    /** <code>usernameCliente</code> memorizza lo username del cliente titolare. */
    private String usernameCliente;

    /** <code>titoloFilm</code> memorizza il titolo del film prenotato. */
    private String titoloFilm;

    /** <code>dataOraProiezione</code> memorizza data e ora della proiezione prenotata. */
    private LocalDateTime dataOraProiezione;

    /** <code>numeroPosti</code> memorizza il numero di posti riservati. */
    private int numeroPosti;

    /** <code>costoSingolo</code> memorizza il costo unitario del singolo biglietto in Euro. */
    private double costoSingolo;

    /** <code>costoTotale</code> memorizza l'importo complessivo della prenotazione in Euro. */
    private double costoTotale;

    /**
     * Costruttore per creare una nuova prenotazione con codice univoco generato automaticamente.
     * @param usernameCliente   lo username del cliente
     * @param titoloFilm        il titolo del film
     * @param dataOraProiezione la data e l'ora della proiezione
     * @param numeroPosti       il numero di biglietti richiesti
     * @param costoSingolo      il costo unitario del singolo biglietto
     */
    public Prenotazione(String usernameCliente, String titoloFilm, LocalDateTime dataOraProiezione,
                        int numeroPosti, double costoSingolo) {
        this.codicePrenotazione = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.usernameCliente = usernameCliente;
        this.titoloFilm = titoloFilm;
        this.dataOraProiezione = dataOraProiezione;
        this.numeroPosti = numeroPosti;
        this.costoSingolo = costoSingolo;
        this.costoTotale = numeroPosti * costoSingolo;
    }

    /**
     * Restituisce il codice univoco della prenotazione.
     * @return il codice univoco a 8 caratteri della prenotazione
     */
    public String getCodicePrenotazione() {
        return codicePrenotazione;
    }

    /**
     * Imposta il codice univoco della prenotazione.
     * @param codicePrenotazione il nuovo codice prenotazione
     */
    public void setCodicePrenotazione(String codicePrenotazione) {
        this.codicePrenotazione = codicePrenotazione;
    }

    /**
     * Restituisce lo username del cliente titolare.
     * @return lo username del cliente titolare
     */
    public String getUsernameCliente() {
        return usernameCliente;
    }

    /**
     * Imposta lo username del cliente titolare.
     * @param usernameCliente il nuovo username del cliente
     */
    public void setUsernameCliente(String usernameCliente) {
        this.usernameCliente = usernameCliente;
    }

    /**
     * Restituisce il titolo del film prenotato.
     * @return il titolo del film prenotato
     */
    public String getTitoloFilm() {
        return titoloFilm;
    }

    /**
     * Imposta il titolo del film prenotato.
     * @param titoloFilm il nuovo titolo del film
     */
    public void setTitoloFilm(String titoloFilm) {
        this.titoloFilm = titoloFilm;
    }

    /**
     * Restituisce data e ora della proiezione prenotata.
     * @return data e ora della proiezione come {@link LocalDateTime}
     */
    public LocalDateTime getDataOraProiezione() {
        return dataOraProiezione;
    }

    /**
     * Imposta data e ora della proiezione prenotata.
     * @param dataOraProiezione la nuova data e ora della proiezione
     */
    public void setDataOraProiezione(LocalDateTime dataOraProiezione) {
        this.dataOraProiezione = dataOraProiezione;
    }

    /**
     * Restituisce data e ora della proiezione formattate come stringa (<code>dd/MM/yyyy HH:mm</code>).
     * @return la data e ora in formato testuale
     */
    public String getDataOraStringa() {
        return dataOraProiezione != null ? dataOraProiezione.format(FORMATTER) : "";
    }

    /**
     * Restituisce il numero di posti prenotati.
     * @return il numero di posti prenotati
     */
    public int getNumeroPosti() {
        return numeroPosti;
    }

    /**
     * Aggiorna il numero di posti e ricalcola automaticamente il costo totale.
     * @param numeroPosti la nuova quantità di posti
     */
    public void setNumeroPosti(int numeroPosti) {
        this.numeroPosti = numeroPosti;
        this.costoTotale = this.numeroPosti * this.costoSingolo;
    }

    /**
     * Restituisce il costo unitario del singolo biglietto.
     * @return il costo unitario del singolo biglietto
     */
    public double getCostoSingolo() {
        return costoSingolo;
    }

    /**
     * Aggiorna il costo unitario e ricalcola automaticamente il costo totale.
     * @param costoSingolo il nuovo prezzo unitario del biglietto
     */
    public void setCostoSingolo(double costoSingolo) {
        this.costoSingolo = costoSingolo;
        this.costoTotale = this.numeroPosti * this.costoSingolo;
    }

    /**
     * Restituisce il costo totale della prenotazione.
     * @return il costo totale della prenotazione
     */
    public double getCostoTotale() {
        return costoTotale;
    }

    /**
     * Imposta il costo totale della prenotazione.
     * @param costoTotale il nuovo costo totale
     */
    public void setCostoTotale(double costoTotale) {
        this.costoTotale = costoTotale;
    }

    /**
     * Restituisce una scheda dettagliata della prenotazione per <code>visualizzaPrenotazione()</code>.
     * @param nomeCompletoCliente nome e cognome del cliente titolare
     * @return stringa multi-riga con tutti i campi richiesti dalle specifiche
     */
    public String toDettaglioString(String nomeCompletoCliente) {
        return String.format(Locale.ITALY,
                "========================================%n" +
                "Codice Prenotazione: %s%n" +
                "Cliente:             %s (%s)%n" +
                "Film:                %s%n" +
                "Data e Ora:          %s%n" +
                "Numero Biglietti:    %d%n" +
                "Costo Unitario:      %.2f€%n" +
                "Costo Totale:        %.2f€%n" +
                "========================================",
                codicePrenotazione, nomeCompletoCliente, usernameCliente,
                titoloFilm, getDataOraStringa(), numeroPosti, costoSingolo, costoTotale);
    }

    /**
     * Restituisce una rappresentazione compatta della prenotazione.
     * @return stringa riassuntiva della prenotazione
     */
    @Override
    public String toString() {
        return String.format(Locale.ITALY,
                "Prenotazione %s: %s il %s - Posti: %d (Unitario: %.2f€ | Totale: %.2f€)",
                codicePrenotazione, titoloFilm, getDataOraStringa(), numeroPosti, costoSingolo, costoTotale);
    }
}