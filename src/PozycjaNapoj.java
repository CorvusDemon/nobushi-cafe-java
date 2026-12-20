public class PozycjaNapoj extends PozycjaMenu {
    private int pojemnoscMl;
    private boolean jestAlkoholowy;

    public PozycjaNapoj(String nazwa, double cena, String opis, int pojemnoscMl, boolean jestAlkoholowy) {
        super(nazwa, cena, opis);
        this.pojemnoscMl = pojemnoscMl;
        this.jestAlkoholowy = jestAlkoholowy;
    }

    @Override
    public String pobierzSzczegoly() {
        String alkohol = jestAlkoholowy ? " (alkoholowy)" : "";
        return super.toString() + "\n   Pojemnosc: " + pojemnoscMl + " ml" + alkohol;
    }
}