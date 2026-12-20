import java.util.ArrayList;
import java.util.List;

public class RaportSprzedazy {
    private List<Zamowienie> zrealizowaneZamowienia;
    private double lacznaKwotaBrutto;
    private double lacznyRabat;
    private int liczbaZamowien;

    public RaportSprzedazy() {
        this.zrealizowaneZamowienia = new ArrayList<>();
        this.lacznaKwotaBrutto = 0.0;
        this.lacznyRabat = 0.0;
        this.liczbaZamowien = 0;
    }

    public void dodajZrealizowaneZamowienie(Zamowienie zamowienie) {
        zrealizowaneZamowienia.add(zamowienie);
        double sumaDoZaplaty = zamowienie.obliczSumeDoZaplaty();
        double rabat = zamowienie.obliczRabat();

        lacznaKwotaBrutto += sumaDoZaplaty + rabat;
        lacznyRabat += rabat;
        liczbaZamowien++;
    }

    public void wyswietlRaport() {
        if (liczbaZamowien == 0) {
            System.out.println("\n=== RAPORT SPRZEDAZY ===\nBrak zrealizowanych zamowien w tej sesji.");
            return;
        }

        System.out.println("\n=== RAPORT SPRZEDAZY – Nobushi ===\n");
        System.out.println("Liczba zrealizowanych zamowien: " + liczbaZamowien);
        System.out.printf("Laczna kwota brutto (przed rabatami): %.2f zl\n", lacznaKwotaBrutto);
        System.out.printf("Laczny udzielony rabat: %.2f zl\n", lacznyRabat);
        System.out.printf("Laczna kwota netto (do kasy): %.2f zl\n", lacznaKwotaBrutto - lacznyRabat);
        
        if (liczbaZamowien > 0) {
            double sredniaWartosc = (lacznaKwotaBrutto - lacznyRabat) / liczbaZamowien;
            System.out.printf("Srednia wartosc zamowienia: %.2f zl\n", sredniaWartosc);
        }

        System.out.println("-----------------------------");
        System.out.println("Raport dotyczy tylko biezacej sesji programu.");
    }

    public int pobierzLiczbeZamowien() {
        return liczbaZamowien;
    }

    public double pobierzLacznaKwoteNetto() {
        return lacznaKwotaBrutto - lacznyRabat;
    }
}