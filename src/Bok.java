public class Bok {
    // Attribut
    private String titel;
    private String författare;
    private int utgivningsår;
    private boolean lånad;

    // Konstruktor
    public Bok(String titel, String författare, int utgivningsår) {
        this.titel = titel;
        this.författare = författare;
        this.utgivningsår = utgivningsår;
        this.lånad = false;
    }

    // Metod: Beskrivning
    public void beskrivning() {
        String status = lånad ? "Utlånad" : "Tillgänglig";
        System.out.println("\"" + titel + "\" av " + författare + " (" + utgivningsår + ") - " + status);
    }

    // Metod: Låna boken
    public void lånabok() {
        if (!lånad) {
            lånad = true;
            System.out.println("Du har nu lånat \"" + titel + "\".");
        } else {
            System.out.println("Boken \"" + titel + "\" är redan utlånad.");
        }
    }

    // Metod: Jämföra utgivningsår
    public boolean ärNyareÄn(Bok annanBok) {
        return this.utgivningsår > annanBok.utgivningsår;
    }

    // Getter för titel (för utskrift)
    public String getTitel() {
        return titel;
    }
}
