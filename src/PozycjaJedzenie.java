public class PozycjaJedzenie extends PozycjaMenu {
    private int kalorie;

    public PozycjaJedzenie(String nazwa, double cena, String opis, int kalorie) {
        super(nazwa, cena, opis);
        this.kalorie = kalorie;
    }

    public int pobierzKalorie() {
        return kalorie;
    }

    @Override
    public String pobierzSzczegoly() {
        return super.toString() + "\n   Kalorycznosc: " + kalorie + " kcal";
    }
}