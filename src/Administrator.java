import java.util.Scanner;

public class Administrator {
    private String login;  // na razie proste, np. "admin"
    private String haslo;

    public Administrator(String login, String haslo) {
        this.login = login;
        this.haslo = haslo;
    }

    // Prosta metoda weryfikacji (w prawdziwym systemie byłoby hashowanie itp.)
    public boolean zweryfikuj(String podanyLogin, String podaneHaslo) {
        return login.equals(podanyLogin) && haslo.equals(podaneHaslo);
    }

    // Zarządzanie menu
    public void zarzadzajMenu(Menu menu, Scanner scanner) {
        while (true) {
            System.out.println("\n=== PANEL ADMINISTRATORA - MENU ===");
            System.out.println("1. Wyswietl aktualne menu");
            System.out.println("2. Dodaj nowa pozycje do menu");
            System.out.println("3. Usun pozycje z menu");
            System.out.println("4. Edytuj cene pozycji");
            System.out.println("0. Powrot do glownego menu");
            System.out.print("Wybierz opcje: ");

            int wybor = scanner.nextInt();
            scanner.nextLine();  // wyczyszczenie bufora

            if (wybor == 0) break;

            switch (wybor) {
                case 1:
                    menu.wyswietlMenu();
                    break;

                case 2:
                    dodajNowaPozycje(menu, scanner);
                    break;

                case 3:
                    System.out.print("Podaj nazwe pozycji do usuniecia: ");
                    String nazwaUsun = scanner.nextLine();
                    menu.usunPozycje(nazwaUsun);
                    System.out.println("Pozycja usunieta (jesli istniala).");
                    break;

                case 4:
                    edytujCenePozycji(menu, scanner);
                    break;

                default:
                    System.out.println("Nieprawidlowa opcja.");
            }
        }
    }

    private void dodajNowaPozycje(Menu menu, Scanner scanner) {
        System.out.println("\nDodawanie nowej pozycji:");
        System.out.print("Typ pozycji (1 - Jedzenie, 2 - Napoj, 3 - Deser): ");
        int typ = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nazwa: ");
        String nazwa = scanner.nextLine();
        System.out.print("Cena (zł): ");
        double cena = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Opis: ");
        String opis = scanner.nextLine();

        PozycjaMenu nowaPozycja = null;

        switch (typ) {
            case 1:  // Jedzenie
                System.out.print("Kalorie: ");
                int kalorie = scanner.nextInt();
                scanner.nextLine();
                nowaPozycja = new PozycjaJedzenie(nazwa, cena, opis, kalorie);
                break;

            case 2:  // Napój
                System.out.print("Pojemnosc (ml): ");
                int pojemnosc = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Czy alkoholowy? (tak/nie): ");
                boolean alkohol = scanner.nextLine().trim().equalsIgnoreCase("tak");
                nowaPozycja = new PozycjaNapoj(nazwa, cena, opis, pojemnosc, alkohol);
                break;

            case 3:  // Deser
                System.out.print("Czy weganski? (tak/nie): ");
                boolean weganski = scanner.nextLine().trim().equalsIgnoreCase("tak");
                nowaPozycja = new PozycjaDeser(nazwa, cena, opis, weganski);
                break;

            default:
                System.out.println("Nieprawidlowy typ pozycji.");
                return;
        }

        if (nowaPozycja != null) {
            menu.dodajPozycje(nowaPozycja);
            System.out.println("Pozycja dodana pomyslnie!");
        }
    }

    private void edytujCenePozycji(Menu menu, Scanner scanner) {
        System.out.print("Podaj nazwe pozycji do edycji ceny: ");
        String nazwa = scanner.nextLine();
        PozycjaMenu pozycja = menu.znajdzPozycjePoNazwie(nazwa);

        if (pozycja == null) {
            System.out.println("Nie znaleziono pozycji o nazwie: " + nazwa);
            return;
        }

        System.out.println("Aktualna cena: " + pozycja.pobierzCene() + " zl");
        System.out.print("Nowa cena: ");
        double nowaCena = scanner.nextDouble();
        scanner.nextLine();

        pozycja.ustawCene(nowaCena);
        System.out.println("Cena zaktualizowana!");
    }

    // Zarządzanie klientami
    public void zarzadzajKlientami(BazaKlientow baza, Scanner scanner) {
        while (true) {
            System.out.println("\n=== PANEL ADMINISTRATORA - KLIENCI ===");
            System.out.println("1. Wyswietl wszystkich klientow");
            System.out.println("2. Dodaj nowego stalego klienta");
            System.out.println("0. Powrot");
            System.out.print("Wybierz opcje: ");

            int wybor = scanner.nextInt();
            scanner.nextLine();

            if (wybor == 0) break;

            switch (wybor) {
                case 1:
                    baza.wyswietlWszystkichKlientow();
                    break;

                case 2:
                    System.out.print("Imie klienta: ");
                    String imie = scanner.nextLine();
                    System.out.print("Numer karty lojalnosciowej (unikalny): ");
                    int numer = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Poczatkowa liczba punktow: ");
                    int punkty = scanner.nextInt();
                    scanner.nextLine();

                    Klient nowy = new Klient(imie, numer, punkty);
                    baza.dodajKlienta(nowy);
                    System.out.println("Klient dodany do bazy!");
                    break;

                default:
                    System.out.println("Nieprawidlowa opcja.");
            }
        }
    }
}