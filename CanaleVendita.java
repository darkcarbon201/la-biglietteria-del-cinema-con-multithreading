import java.util.Random;

public class CanaleVendita implements Runnable {
    private String nome;
    private Cinema cinema;
    private int bigliettiVenduti = 0;

    public CanaleVendita(String nome, Cinema cinema) {
        this.nome = nome;
        this.cinema = cinema;
    }

    public int getBigliettiVenduti() {
        return bigliettiVenduti;
    }

    public String getNome() {
        return nome;
    }

    public void run() {
        Random random = new Random();

        while (!cinema.esaurito()) {
            try {
                Thread.sleep(200 + random.nextInt(600)); // intervallo casuale
            } catch (InterruptedException e) {
                System.out.println(nome + " interrotto");
                return;
            }

            int numBiglietti = 1 + random.nextInt(5);             
            int riga = random.nextInt(10);                        
            int colonna = random.nextInt(10 - numBiglietti + 1);  

            if (cinema.acquista(nome, numBiglietti, riga, colonna)) {
                bigliettiVenduti = bigliettiVenduti + numBiglietti;
            }
        }
        System.out.println("\n" + nome + " termina: posti esauriti");
    }
}