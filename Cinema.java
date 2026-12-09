public class Cinema {
    private boolean[][] posti = new boolean[10][10]; // true = occupato
    private int postiDisponibili = 100;

    
    private void mostraMatrice() {
        System.out.println("    0  1  2  3  4  5  6  7  8  9");
        for (int r = 0; r < 10; r++) {
            System.out.print(r + "  ");
            for (int c = 0; c < 10; c++) {
                if (posti[r][c]) {
                    System.out.print("[X]");
                } else {
                    System.out.print("[ ]");
                }
            }
            System.out.println();
        }
    }

    public synchronized boolean esaurito() {
        return postiDisponibili == 0;
    }

    public synchronized int getPostiDisponibili() {
        return postiDisponibili;
    }

    
    public synchronized boolean acquista(String canale, int numBiglietti, int riga, int colonna) {
        System.out.println("\n" + canale + " richiede " + numBiglietti
                + " biglietti: riga " + riga + ", colonne " + colonna
                + "-" + (colonna + numBiglietti - 1));

        // 5. posti esauriti
        if (postiDisponibili == 0) {
            System.out.println("RIFIUTATO: posti esauriti");
            return false;
        }

        // 1. verifica disponibilità (numero totale)
        if (numBiglietti > postiDisponibili) {
            System.out.println("RIFIUTATO: restano solo " + postiDisponibili + " posti");
            return false;
        }

        // 1. verifica disponibilità dei posti scelti
        for (int c = colonna; c < colonna + numBiglietti; c++) {
            if (posti[riga][c]) {
                System.out.println("RIFIUTATO: posto " + riga + "-" + c + " già occupato");
                return false;
            }
        }

      
        System.out.println("Matrice prima dell'acquisto:");
        mostraMatrice();

        for (int c = colonna; c < colonna + numBiglietti; c++) {
            posti[riga][c] = true;
        }

       
        postiDisponibili = postiDisponibili - numBiglietti;

        
        System.out.println("ACQUISTO AUTORIZZATO per " + canale + ". Posti disponibili: "
                + postiDisponibili);
        return true;
    }
}