/*
 * Progetto CineMax - Laboratorio Interdisciplinare A
 * Autori:
 * - Daniele Paoli, Matricola: 761614, Sede: VA
 * - Edoardo Pigni, Matricola: 761118, Sede: VA
 * - Anes Khaia, Matricola: 760038, Sede: VA
 */
package cinemax;

import java.io.Serializable;

/**
 * Rappresenta un utente registrato all'interno della piattaforma CineMax.
 * <p>Modella le informazioni anagrafiche, le credenziali di autenticazione
 * (con password salvata in formato cifrato) e il ruolo operativo nel sistema.
 * @author Daniele Paoli
 * @author Edoardo Pigni
 * @author Anes Khaia
 * @version 1.1
 */
public class Utente implements Serializable {

    /** <code>serialVersionUID</code> identifica la versione della classe per la serializzazione. */
    private static final long serialVersionUID = 2L;

    /** <code>nome</code> memorizza il nome anagrafico dell'utente. */
    private String nome;

    /** <code>cognome</code> memorizza il cognome anagrafico dell'utente. */
    private String cognome;

    /** <code>username</code> memorizza l'identificativo univoco per l'accesso al sistema. */
    private String username;

    /** <code>password</code> memorizza l'hash cifrato SHA-256 della password dell'account. */
    private String password;

    /** <code>dataNascita</code> memorizza la data di nascita in formato testuale (facoltativa). */
    private String dataNascita;

    /** <code>luogoDomicilio</code> memorizza il comune di domicilio dell'utente. */
    private String luogoDomicilio;

    /** <code>ruolo</code> indica il ruolo applicativo (<code>CLIENTE</code>, <code>PROIEZIONISTA</code>, <code>BIGLIETTAIO</code>). */
    private String ruolo;

    /**
     * Costruisce una nuova istanza di <code>Utente</code>.
     * @param nome           il nome dell'utente
     * @param cognome        il cognome dell'utente
     * @param username       l'identificativo univoco di login
     * @param password       la password in formato cifrato
     * @param dataNascita    la data di nascita (può essere vuota)
     * @param luogoDomicilio il luogo di domicilio
     * @param ruolo          il ruolo applicativo dell'utente
     */
    public Utente(String nome, String cognome, String username, String password,
                  String dataNascita, String luogoDomicilio, String ruolo) {
        this.nome = nome;
        this.cognome = cognome;
        this.username = username;
        this.password = password;
        this.dataNascita = dataNascita;
        this.luogoDomicilio = luogoDomicilio;
        this.ruolo = ruolo;
    }

    /**
     * Restituisce il nome anagrafico dell'utente.
     * @return il nome anagrafico dell'utente
     */
    public String getNome() {
        return nome;
    }

    /**
     * Imposta il nome anagrafico dell'utente.
     * @param nome il nuovo nome da impostare
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Restituisce il cognome anagrafico dell'utente.
     * @return il cognome anagrafico dell'utente
     */
    public String getCognome() {
        return cognome;
    }

    /**
     * Imposta il cognome anagrafico dell'utente.
     * @param cognome il nuovo cognome da impostare
     */
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    /**
     * Restituisce nome e cognome concatenati.
     * @return stringa nel formato <code>"Nome Cognome"</code>
     */
    public String getNomeCompleto() {
        return nome + " " + cognome;
    }

    /**
     * Restituisce lo username univoco dell'account.
     * @return lo username univoco dell'account
     */
    public String getUsername() {
        return username;
    }

    /**
     * Imposta lo username univoco dell'account.
     * @param username il nuovo username da impostare
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Restituisce l'hash cifrato della password.
     * @return l'hash cifrato della password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Imposta l'hash cifrato della password.
     * @param password il nuovo hash cifrato della password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Restituisce la data di nascita dell'utente.
     * @return la data di nascita (o stringa vuota se non specificata)
     */
    public String getDataNascita() {
        return dataNascita;
    }

    /**
     * Imposta la data di nascita dell'utente.
     * @param dataNascita la nuova data di nascita
     */
    public void setDataNascita(String dataNascita) {
        this.dataNascita = dataNascita;
    }

    /**
     * Restituisce il luogo di domicilio dell'utente.
     * @return il luogo di domicilio
     */
    public String getLuogoDomicilio() {
        return luogoDomicilio;
    }

    /**
     * Imposta il luogo di domicilio dell'utente.
     * @param luogoDomicilio il nuovo luogo di domicilio
     */
    public void setLuogoDomicilio(String luogoDomicilio) {
        this.luogoDomicilio = luogoDomicilio;
    }

    /**
     * Restituisce il ruolo applicativo assegnato.
     * @return il ruolo applicativo assegnato
     */
    public String getRuolo() {
        return ruolo;
    }

    /**
     * Imposta il ruolo applicativo dell'utente.
     * @param ruolo il nuovo ruolo da assegnare
     */
    public void setRuolo(String ruolo) {
        this.ruolo = ruolo;
    }

    /**
     * Restituisce una rappresentazione sintetica dell'utente.
     * @return stringa riassuntiva con username, nominativo e ruolo
     */
    @Override
    public String toString() {
        return "Utente [" + username + "] (" + getNomeCompleto() + ") - Ruolo: " + ruolo;
    }
}