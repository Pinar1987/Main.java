import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Skapa bok-objekt
        Bok bok1 = new Bok("Sagan om Ringen", "J.R.R. Tolkien", 1954);
        Bok bok2 = new Bok("Harry Potter och De Vises Sten", "J.K. Rowling", 1997);
        Bok bok3 = new Bok("Ett litet liv", "Hanya Yanagihara", 2015);

        //en lista
        ArrayList<Bok> bibliotek = new ArrayList<>();
        bibliotek.add(bok1);
        bibliotek.add(bok2);
        bibliotek.add(bok3);

        // Skriv ut alla böcker
        System.out.println("📚 Bibliotekets böcker:");
        for (Bok bok : bibliotek) {
            bok.beskrivning();
        }

        // Låna en bok
        System.out.println("\n📖 Lånar 'Harry Potter'...");
        bok2.lånabok();

        // Jämför två böcker
        System.out.println("\n📅 Jämför utgivningsår:");
        if (bok3.ärNyareÄn(bok1)) {
            System.out.println("\"" + bok3.getTitel() + "\" är nyare än \"" + bok1.getTitel() + "\".");
        } else {
            System.out.println("\"" + bok1.getTitel() + "\" är nyare än \"" + bok3.getTitel() + "\".");
        }
    }
}
