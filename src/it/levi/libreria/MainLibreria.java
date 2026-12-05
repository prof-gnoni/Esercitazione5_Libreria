package it.levi.libreria;

import java.util.Scanner;

/**
 * Esercitazione 5 - Libreria. Array di oggetti, versione "tutto dentro il main": una piccola libreria di 3 libri.
 *
 * <p>Novità rispetto alla lezione: invece di avere tre variabili separate (l1, l2, l3)
 * usiamo UN array che contiene tre riferimenti a oggetti {@link Libro}.</p>
 *
 * <p>Ogni blocco numerato di questo main (caricare, visualizzare, calcolare il totale,
 * trovare il più caro, cercare per autore) diventerà un METODO della futura classe
 * {@code Biblioteca}, che conterrà l'array al suo interno.</p>
 */
public class MainLibreria {

    /**
     * Punto di partenza del programma.
     *
     * @param args non usati
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        /* =====================================================================
         * 1) CREO L'ARRAY
         * new Libro[3] crea TRE POSTI per riferimenti a Libro, ma NESSUN libro:
         * ogni posto vale null. Gli oggetti vanno creati uno per uno con new Libro(...).
         * ===================================================================== */
        Libro[] libreria = new Libro[3];

        // ATTENZIONE: qui libreria[0] vale ancora null.
        // libreria[0].visualizza();   // togliendo il commento: NullPointerException

        /* =====================================================================
         * 2) CARICO I LIBRI
         * Ogni elemento dell'array si usa come una normale variabile di tipo Libro.
         * Uso entrambi i costruttori, come nella lezione.
         * ===================================================================== */
        libreria[0] = new Libro("Il barone rampante", "Italo Calvino", 280, 11.90);
        libreria[1] = new Libro("I promessi sposi", "Alessandro Manzoni", 720, 12.50);

        libreria[2] = new Libro();                 // costruttore vuoto...
        libreria[2].setTitolo("Le città invisibili");   // ...poi completo con i setter
        libreria[2].setAutore("Italo Calvino");
        libreria[2].setPagine(176);
        libreria[2].setPrezzo(10.00);

        /* =====================================================================
         * 3) VISUALIZZO TUTTA LA LIBRERIA CON IL FOR
         * libreria.length vale 3: usarlo al posto del numero 3 rende il ciclo corretto
         * anche se un giorno l'array diventa più grande.
         * Gli indici vanno da 0 a length - 1; all'utente mostriamo i + 1 (da 1 a 3).
         * ===================================================================== */
        System.out.println("===== LA MIA LIBRERIA =====");
        for (int i = 0; i < libreria.length; i++) {
            System.out.println("Libro n. " + (i + 1));
            libreria[i].visualizza();
        }

        /* =====================================================================
         * 4) VALORE TOTALE DELLA LIBRERIA
         * Accumulo in una variabile i prezzi letti con il getter.
         * ===================================================================== */
        double totale = 0;
        for (int i = 0; i < libreria.length; i++) {
            totale = totale + libreria[i].getPrezzo();
        }
        System.out.printf("Valore totale della libreria: %.2f euro%n", totale);

        /* =====================================================================
         * 5) IL LIBRO PIÙ CARO
         * Ricerca del massimo: suppongo che il più caro sia il primo, poi confronto
         * con tutti gli altri e, se ne trovo uno più caro, ricordo la sua POSIZIONE.
         * ===================================================================== */
        int posPiuCaro = 0;
        for (int i = 1; i < libreria.length; i++) {
            if (libreria[i].getPrezzo() > libreria[posPiuCaro].getPrezzo()) {
                posPiuCaro = i;
            }
        }
        System.out.println("Il libro più caro è:");
        libreria[posPiuCaro].visualizza();

        /* =====================================================================
         * 6) CERCO I LIBRI DI UN AUTORE
         * Scorro tutto l'array e visualizzo i libri il cui autore CONTIENE il testo
         * cercato: così basta scrivere "calvino" per trovare "Italo Calvino".
         * Porto tutto in minuscolo, così maiuscole e minuscole non contano.
         * La variabile "trovato" mi dice, alla fine, se ne ho trovato almeno uno.
         * ===================================================================== */
        String autoreCercato;
        do {
            System.out.print("Di quale autore cerchi i libri? ");
            autoreCercato = in.nextLine().trim();
            if (autoreCercato.isEmpty()) {
                System.out.println("Scrivi almeno una parte del nome.");
            }
        } while (autoreCercato.isEmpty());

        boolean trovato = false;
        for (int i = 0; i < libreria.length; i++) {
            if (libreria[i].getAutore().toLowerCase().contains(autoreCercato.toLowerCase())) {
                libreria[i].visualizza();
                trovato = true;
            }
        }
        if (!trovato) {
            System.out.println("Nessun libro di " + autoreCercato + " nella libreria.");
        }

        /* =====================================================================
         * 7) SCELGO UN LIBRO E LO LEGGO
         * L'utente ragiona da 1 a 3, l'array da 0 a 2: controllo il numero e poi
         * tolgo 1 per ottenere l'indice. Un indice sbagliato (es. libreria[3])
         * farebbe terminare il programma con ArrayIndexOutOfBoundsException.
         * ===================================================================== */
        int scelta;
        do {
            System.out.print("Quale libro vuoi leggere (1-" + libreria.length + ")? ");
            scelta = in.nextInt();
            in.nextLine();
            if (scelta < 1 || scelta > libreria.length) {
                System.out.println("Numero non valido.");
            }
        } while (scelta < 1 || scelta > libreria.length);

        Libro scelto = libreria[scelta - 1];   // un'altra variabile che punta allo STESSO oggetto
        System.out.print("Quante pagine hai letto de \"" + scelto.getTitolo() + "\"? ");
        int lette = in.nextInt();
        in.nextLine();
        if (scelto.leggi(lette)) {
            System.out.printf("Hai letto il %.1f%% del libro.%n", scelto.percentualeLettura());
        } else {
            System.out.println("Numero di pagine non valido.");
        }

        // Il libro è cambiato anche DENTRO l'array: "scelto" e libreria[scelta - 1]
        // sono due riferimenti allo stesso oggetto.
        System.out.println("===== LIBRERIA AGGIORNATA =====");
        for (int i = 0; i < libreria.length; i++) {
            System.out.println("Libro n. " + (i + 1));
            libreria[i].visualizza();
        }

        in.close();
    }
}
