public class Klient {
    private String imie;
    private int numerKarty;          // unikalny numer karty stałego klienta
    private int punktyLojalnosciowe;

    public Klient(String imie, int numerKarty, int poczatkowePunkty) {
        this.imie = imie;
        this.numerKarty = numerKarty;
        this.punktyLojalnosciowe = poczatkowePunkty;
    }

    public String pobierzImie() {
        return imie;
    }

    public int pobierzNumerKarty() {
        return numerKarty;
    }

    public int pobierzPunkty() {
        return punktyLojalnosciowe;
    }

    public void dodajPunkty(int ile) {
        punktyLojalnosciowe += ile;
    }

    // Prosty system rabatów według poziomu
    public double pobierzProcentRabatu() {
        if (punktyLojalnosciowe >= 200) {
            return 0.15;  // 15% – złoty poziom
        } else if (punktyLojalnosciowe >= 80) {
            return 0.10;  // 10% – srebrny
        } else if (punktyLojalnosciowe >= 20) {
            return 0.05;  // 5% – brązowy
        } else {
            return 0.0;
        }
    }

    @Override
    public String toString() {
        String poziom;
        if (punktyLojalnosciowe >= 200) poziom = "Zloty";
        else if (punktyLojalnosciowe >= 80) poziom = "Srebrny";
        else if (punktyLojalnosciowe >= 20) poziom = "Brazowy";
        else poziom = "Zwykly";

        return String.format("Klient: %s | Nr karty: %d | Punkty: %d | Poziom: %s | Rabat: %.0f%%",
                imie, numerKarty, punktyLojalnosciowe, poziom, pobierzProcentRabatu() * 100);
    }
}