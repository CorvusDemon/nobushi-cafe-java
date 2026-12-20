public abstract class PozycjaMenu {
    private String nazwa;
    private double cena;
    private String opis;

    public PozycjaMenu(String nazwa, double cena, String opis) {
        this.nazwa = nazwa;
        this.cena = cena;
        this.opis = opis;
    }

    // Gettery
    public String pobierzNazwe() {
        return nazwa;
    }

    public double pobierzCene() {
        return cena;
    }

    public String pobierzOpis() {
        return opis;
    }

    // Settery (dla administratora)
    public void ustawCene(double nowaCena) {
        this.cena = nowaCena;
    }

    public void ustawOpis(String nowyOpis) {
        this.opis = nowyOpis;
    }

    // Abstrakcyjna metoda do wyświetlania szczegółów
    public abstract String pobierzSzczegoly();

    @Override
    public String toString() {
        return String.format("%s - %.2f zl\n   %s", nazwa, cena, opis);
    }
}