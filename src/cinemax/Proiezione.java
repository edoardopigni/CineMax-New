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

/**
 * Rappresenta una singola proiezione cinematografica programmata nel palinsesto del cinema.
 * @author Daniele Paoli
 * @author Edoardo Pigni
 * @author Anes Khaia
 * @version 1.1
 */
public class Proiezione implements Serializable {

    /** <code>serialVersionUID</code> identifica la versione della classe per la serializzazione. */
    private static final long serialVersionUID = 2L;

    /** <code>POSTI_TOTALI</code> definisce la capienza massima della sala monosala (200 posti). */
    public static final int POSTI_TOTALI = 200;

    /** <code>dataOraProiezione</code> memorizza data e ora di programmazione della proiezione. */
    private LocalDateTime dataOraProiezione;

    /** <code>titoloFilm</code> memorizza il titolo dell'opera cinematografica proiettata. */
    private String titoloFilm;

    /** <code>genere</code> memorizza il genere cinematografico del film. */
    private String genere;

    /** <code>regista</code> memorizza nome e cognome del regista del film. */
    private String regista;

    /** <code>anno</code> memorizza l'anno di uscita del film. */
    private int anno;

    /** <code>durataMinuti</code> memorizza la durata complessiva in minuti. */
    private int durataMinuti;

    /** <code>etaMinima</code> memorizza l'età minima richiesta per la visione. */
    private int etaMinima;

    /** <code>prezzoBiglietto</code> memorizza il costo unitario del biglietto in Euro. */
    private double prezzoBiglietto;

    /**
     * Costruttore predefinito privo di argomenti.
     */
    public Proiezione() {
    }

    /**
     * Costruttore completo per inizializzare una proiezione cinematografica.
     * @param dataOraProiezione data e ora dello spettacolo
     * @param titoloFilm        titolo del film
     * @param genere            genere cinematografico
     * @param regista           regista del film
     * @param anno              anno di produzione
     * @param durataMinuti      durata in minuti
     * @param etaMinima         età minima richiesta
     * @param prezzoBiglietto   tariffa unitaria del biglietto
     */
    public Proiezione(LocalDateTime dataOraProiezione, String titoloFilm, String genere, String regista,
                      int anno, int durataMinuti, int etaMinima, double prezzoBiglietto) {
        this.dataOraProiezione = dataOraProiezione;
        this.titoloFilm = titoloFilm;
        this.genere = genere;
        this.regista = regista;
        this.anno = anno;
        this.durataMinuti = durataMinuti;
        this.etaMinima = etaMinima;
        this.prezzoBiglietto = prezzoBiglietto;
    }

    /**
     * Restituisce data e ora della proiezione.
     * @return data e ora della proiezione
     */
    public LocalDateTime getDataOraProiezione() {
        return dataOraProiezione;
    }

    /**
     * Imposta data e ora della proiezione.
     * @param dataOraProiezione la nuova data e ora della proiezione
     */
    public void setDataOraProiezione(LocalDateTime dataOraProiezione) {
        this.dataOraProiezione = dataOraProiezione;
    }

    /**
     * Restituisce il titolo del film.
     * @return il titolo del film
     */
    public String getTitoloFilm() {
        return titoloFilm;
    }

    /**
     * Imposta il titolo del film.
     * @param titoloFilm il nuovo titolo del film
     */
    public void setTitoloFilm(String titoloFilm) {
        this.titoloFilm = titoloFilm;
    }

    /**
     * Restituisce il genere del film.
     * @return il genere del film
     */
    public String getGenere() {
        return genere;
    }

    /**
     * Imposta il genere del film.
     * @param genere il nuovo genere del film
     */
    public void setGenere(String genere) {
        this.genere = genere;
    }

    /**
     * Restituisce il regista del film.
     * @return il regista del film
     */
    public String getRegista() {
        return regista;
    }

    /**
     * Imposta il regista del film.
     * @param regista il nuovo regista del film
     */
    public void setRegista(String regista) {
        this.regista = regista;
    }

    /**
     * Restituisce l'anno di uscita del film.
     * @return l'anno di uscita del film
     */
    public int getAnno() {
        return anno;
    }

    /**
     * Imposta l'anno di uscita del film.
     * @param anno il nuovo anno di uscita
     */
    public void setAnno(int anno) {
        this.anno = anno;
    }

    /**
     * Restituisce la durata del film in minuti.
     * @return la durata del film in minuti
     */
    public int getDurataMinuti() {
        return durataMinuti;
    }

    /**
     * Imposta la durata del film in minuti.
     * @param durataMinuti la nuova durata in minuti
     */
    public void setDurataMinuti(int durataMinuti) {
        this.durataMinuti = durataMinuti;
    }

    /**
     * Restituisce l'età minima richiesta per la visione.
     * @return l'età minima richiesta
     */
    public int getEtaMinima() {
        return etaMinima;
    }

    /**
     * Imposta l'età minima richiesta per la visione.
     * @param etaMinima la nuova età minima
     */
    public void setEtaMinima(int etaMinima) {
        this.etaMinima = etaMinima;
    }

    /**
     * Restituisce il prezzo unitario del biglietto.
     * @return il prezzo unitario del biglietto
     */
    public double getPrezzoBiglietto() {
        return prezzoBiglietto;
    }

    /**
     * Imposta il prezzo unitario del biglietto.
     * @param prezzoBiglietto il nuovo prezzo del biglietto
     */
    public void setPrezzoBiglietto(double prezzoBiglietto) {
        this.prezzoBiglietto = prezzoBiglietto;
    }

    /**
     * Restituisce una scheda completa con tutti i dettagli della proiezione e i posti liberi.
     * @param postiLiberi il numero di posti ancora disponibili in sala
     * @return stringa multi-riga formattata per la funzione <code>visualizzaProiezione()</code>
     */
    public String toDettaglioString(int postiLiberi) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format(Locale.ITALY,
                "========================================%n" +
                "Titolo:         %s%n" +
                "Genere:         %s%n" +
                "Regista:        %s%n" +
                "Anno:           %d%n" +
                "Durata:         %d min%n" +
                "Età minima:     %d+%n" +
                "Data e Ora:     %s%n" +
                "Prezzo:         %.2f€%n" +
                "Posti liberi:   %d / %d%n" +
                "========================================",
                titoloFilm, genere, regista, anno, durataMinuti, etaMinima,
                dataOraProiezione.format(formatter), prezzoBiglietto,
                postiLiberi, POSTI_TOTALI);
    }

    /**
     * Restituisce una rappresentazione compatta della proiezione per gli elenchi.
     * @return stringa nel formato <code>"GG/MM/AAAA HH:mm | Titolo (Anno) [Genere] - Prezzo€"</code>
     */
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format(Locale.ITALY, "%s | %s (%d) [%s] - %.2f€",
                dataOraProiezione.format(formatter), titoloFilm, anno, genere, prezzoBiglietto);
    }
}