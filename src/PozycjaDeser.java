public class PozycjaDeser extends PozycjaMenu {
    private boolean jestWeganski;

    public PozycjaDeser(String nazwa, double cena, String opis, boolean jestWeganski) {
        super(nazwa, cena, opis);
        this.jestWeganski = jestWeganski;
    }

    @Override
    public String pobierzSzczegoly() {
        String weganski = jestWeganski ? " (weganski)" : "";
        return super.toString() + "\n   " + weganski;
    }
}