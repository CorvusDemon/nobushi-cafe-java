import java.util.ArrayList;
import java.util.List;

public class Zamowienie {
    private List<PozycjaMenu> pozycjeWZamowieniu;
    private Klient klient;           // null = gość
    private double sumaBezRabatu;
    private double rabatProcent;

    public Zamowienie() {
        this.pozycjeWZamowieniu = new ArrayList<>();
        this.klient = null;
        this.sumaBezRabatu = 0.0;
        this.rabatProcent = 0.0;
    }

    public void ustawKlienta(Klient klient) {
        this.klient = klient;
        if (klient != null) {
            this.rabatProcent = klient.pobierzProcentRabatu();
        } else {
            this.rabatProcent = 0.0;
        }
    }

    public void dodajPozycje(PozycjaMenu pozycja) {
        pozycjeWZamowieniu.add(pozycja);
        sumaBezRabatu += pozycja.pobierzCene();
        System.out.println("Dodano: " + pozycja.pobierzNazwe() + " (" + String.format("%.2f", pozycja.pobierzCene()) + " zl)");
    }

    public double obliczSumeBezRabatu() {
        return sumaBezRabatu;
    }

    public double obliczRabat() {
        return sumaBezRabatu * rabatProcent;
    }

    public double obliczSumeDoZaplaty() {
        return sumaBezRabatu - obliczRabat();
    }

    // Dodana metoda – wymagana w KawiarniaApp do sprawdzania czy zamówienie jest puste
    public List<PozycjaMenu> pobierzPozycje() {
        return new ArrayList<>(pozycjeWZamowieniu); // bezpieczna kopia
    }

    public void wyswietlZamowienie() {
        if (pozycjeWZamowieniu.isEmpty()) {
            System.out.println("Twoje zamowienie jest puste.");
            return;
        }

        System.out.println("\n=== TWOJE ZAMOWIENIE ===\n");
        int numer = 1;
        for (PozycjaMenu p : pozycjeWZamowieniu) {
            System.out.printf("%d. %s - %.2f zl\n", numer, p.pobierzNazwe(), p.pobierzCene());
            numer++;
        }

        System.out.println("-----------------------------");
        System.out.printf("Suma bez rabatu: %.2f zl\n", sumaBezRabatu);

        if (rabatProcent > 0) {
            System.out.printf("Rabat (%.0f%%): -%.2f zl\n", rabatProcent * 100, obliczRabat());
        }

        System.out.printf("Do zaplaty: %.2f zl\n", obliczSumeDoZaplaty());

        if (klient != null) {
            System.out.println("Klient: " + klient.pobierzImie() + " (nr karty: " + klient.pobierzNumerKarty() + ")");
            System.out.println("Poziom rabatu: " + String.format("%.0f", klient.pobierzProcentRabatu() * 100) + "%");
        } else {
            System.out.println("Zamowienie goscia bez rabatu lojalnosciowego");
        }
    }

    public void finalizujZamowienie(BazaKlientow baza) {
        if (klient != null && baza != null) {
            int nowePunkty = (int) (obliczSumeDoZaplaty() / 10.0); // np. 1 punkt za każde 10 zł
            klient.dodajPunkty(nowePunkty);
            baza.zapiszDoPliku();  // aktualizacja pliku po zmianie punktów
            System.out.println("Zamowienie oplacone! Dodano " + nowePunkty + " punktow lojalnosciowych.");
        } else {
            System.out.println("Zamowienie oplacone (gosc). Brak punktow.");
        }
    }
}