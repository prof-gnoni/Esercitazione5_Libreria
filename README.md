# Esercitazione5 - Libreria

Array di oggetti, versione "tutto dentro il main": una piccola libreria di 3 libri.

## Come aprirlo
1. Scompatta lo zip.
2. IntelliJ IDEA → File → Open → seleziona la cartella `Esercitazione5_Libreria`.
3. Se IntelliJ chiede l'SDK: File → Project Structure → Project → SDK (va bene qualsiasi JDK dal 17 in su).
4. Nel menu di avvio in alto a destra scegli **Esercitazione5 - Libreria** e premi Run
   (oppure tasto destro su `MainLibreria` → Run).

## Contenuto (package `it.levi.libreria`)
- `Libro.java`: la classe della lezione (attributi privati, due costruttori, getter, setter, `visualizza()`).
- `MainLibreria.java`: un array di 3 `Libro` gestito tutto nel `main`:
  1. creazione dell'array (3 posti vuoti, cioè `null`);
  2. caricamento dei 3 libri (costruttore con parametri e costruttore vuoto + setter);
  3. visualizzazione con il `for`;
  4. valore totale della libreria;
  5. libro più caro;
  6. ricerca dei libri di un autore (anche con una parte del nome);
  7. scelta di un libro da leggere e libreria aggiornata.

I blocchi 2-6 diventeranno i metodi della classe `Biblioteca` nell'esercitazione successiva.
