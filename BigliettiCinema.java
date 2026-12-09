public class BigliettiCinema {
    public static void main(String[] args) {
        Cinema cinema = new Cinema();

        CanaleVendita c1 = new CanaleVendita("Biglietteria 1", cinema);
        CanaleVendita c2 = new CanaleVendita("Biglietteria 2", cinema);
        CanaleVendita c3 = new CanaleVendita("Sito Web", cinema);
        CanaleVendita c4 = new CanaleVendita("App", cinema);

        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);
        Thread t3 = new Thread(c3);
        Thread t4 = new Thread(c4);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            System.out.println("Main interrotto");
        }

        System.out.println("\n===== RIEPILOGO FINALE =====");
        System.out.println(c1.getNome() + ": " + c1.getBigliettiVenduti() + " biglietti");
        System.out.println(c2.getNome() + ": " + c2.getBigliettiVenduti() + " biglietti");
        System.out.println(c3.getNome() + ": " + c3.getBigliettiVenduti() + " biglietti");
        System.out.println(c4.getNome() + ": " + c4.getBigliettiVenduti() + " biglietti");
        int totale = c1.getBigliettiVenduti() + c2.getBigliettiVenduti()
                + c3.getBigliettiVenduti() + c4.getBigliettiVenduti();
        System.out.println("Totale venduti: " + totale);
        System.out.println("Posti disponibili: " + cinema.getPostiDisponibili());
    }
}