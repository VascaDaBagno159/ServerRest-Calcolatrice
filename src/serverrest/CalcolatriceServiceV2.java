/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package serverrest;

/**
 *
 * @author delfo
 */
public class CalcolatriceServiceV2 extends CalcolatriceServiceV1 {

    /**
     * Esegue l'operazione matematica richiesta
     *
     * @param operando1 Il primo operando
     * @param operando2 Il secondo operando
     * @param operatore L'operatore (SOMMA, SOTTRAZIONE, MOLTIPLICAZIONE,
     * DIVISIONE)
     * @return Il risultato dell'operazione
     * @throws IllegalArgumentException se l'operatore non è valido o divisione
     * per zero
     */
    public static double calcola(double op1, double op2, String oper) {
        String op = oper.toUpperCase().trim();

        switch (op) {
            case "POTENZA":
            case "POW":
            case "^":
                return Math.pow(op1, op2);

            case "MODULO":
            case "MOD":
            case "%":
                return op1 % op2;


            case "RADICE":
            case "SQRT":
                return Math.pow(op1, 1.0 / op2);

            default:
// Riusa le operazioni base della classe padre
                return CalcolatriceServiceV1.calcola(op1, op2, oper);
        }
    }
}
