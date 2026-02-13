/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package serverrest;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 *
 * @author delfo
 */
public class OperazioneResponseV2 extends OperazioneResponseV1 {


    // Campi aggiuntivi per v2
    private String timestamp;
    private String versione_api;
    private String request_id;

    // Costruttore vuoto necessario per GSON
    public OperazioneResponseV2() {
        super();
    }

    // Costruttore con parametri
    public OperazioneResponseV2(double operando1, double operando2,
            String operatore, double risultato) {

          super(operando1, operando2, operatore, risultato);
        // Metadata automatici
        this.timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.versione_api = "2.0";
        this.request_id = UUID.randomUUID().toString();
    }


    public String getTimestamp() {
        return timestamp;
    }

    public String getVersione_api() {
        return versione_api;
    }

    public String getRequest_id() {
        return request_id;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public void setVersione_api(String versione_api) {
        this.versione_api = versione_api;
    }

    public void setRequest_id(String request_id) {
        this.request_id = request_id;
    }

}
