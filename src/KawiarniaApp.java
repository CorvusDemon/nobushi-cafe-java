import java.util.Scanner;

public class KawiarniaApp {
    private static final String ADMIN_LOGIN = "admin";
    private static final String ADMIN_HASLO = "nobushi123";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Menu menu = new Menu();
        menu.dodajPrzykładoweDane();  // wypełniamy przykładowym menu

        BazaKlientow bazaKlientow = new BazaKlientow();
        Administrator admin = new Administrator(ADMIN_LOGIN, ADMIN_HASLO);

        RaportSprzedazy raport = new RaportSprzedazy();

        System.out.println("=====================================");
        System.out.println("   Witaj w Nobushi   ");
        System.out.println("=====================================\n");

        while (true) {
            System.out.println("\n=== GLOWNE MENU ===");
            System.out.println("1. Wejdz jako GOSC");
            System.out.println("2. Wejdz jako STALY KLIENT (karta lojalnosciowa)");
            System.out.println("3. Panel ADMINISTRATORA");
            System.out.println("4. Pokaz raport sprzedazy (admin)");
            System.out.println("0. Wyjdz z programu");
            System.out.print("Wybierz opcje: ");

            int opcja = scanner.nextInt();
            scanner.nextLine();  // czyscimy bufor

            if (opcja == 0) {
                System.out.println("\nDziekujemy! Do zobaczenia w Nobushi!");
                break;
            }

            switch (opcja) {
                case 1: // Gosć
                    obslugaZamowienia(null, menu, raport, scanner, bazaKlientow);
                    break;

                case 2: // Stały klient
                    System.out.print("Podaj numer karty lojalnosciowej: ");
                    int numerKarty = scanner.nextInt();
                    scanner.nextLine();

                    Klient klient = bazaKlientow.znajdzPoNumerzeKarty(numerKarty);
                    if (klient == null) {
                        System.out.println("Nie znaleziono klienta o numerze karty " + numerKarty + ".");
                        System.out.println("Zamowienie zostanie zrealizowane jako gosc.");
                        obslugaZamowienia(null, menu, raport, scanner, bazaKlientow);
                    } else {
                        System.out.println("Witaj " + klient.pobierzImie() + "! Twoj aktualny rabat: " 
                                           + (klient.pobierzProcentRabatu() * 100) + "%");
                        obslugaZamowienia(klient, menu, raport, scanner, bazaKlientow);
                    }
                    break;

                case 3: // Administrator
                    System.out.print("Login: ");
                    String login = scanner.nextLine();
                    System.out.print("Haslo: ");
                    String haslo = scanner.nextLine();

                    if (admin.zweryfikuj(login, haslo)) {
                        System.out.println("Zalogowano jako administrator.");
                        panelAdministratora(admin, menu, bazaKlientow, scanner);
                    } else {
                        System.out.println("Bledny login lub haslo!");
                    }
                    break;

                case 4:
                    // Tylko admin może zobaczyc raport (prosta weryfikacja)
                    System.out.print("Podaj haslo administratora do raportu: ");
                    String hasloRaport = scanner.nextLine();
                    if (hasloRaport.equals(ADMIN_HASLO)) {
                        raport.wyswietlRaport();
                    } else {
                        System.out.println("Brak dostepu.");
                    }
                    break;

                default:
                    System.out.println("Nieprawidlowa opcja.");
            }
        }

        scanner.close();
    }

    private static void obslugaZamowienia(Klient klient, Menu menu, RaportSprzedazy raport, Scanner scanner, BazaKlientow bazaKlientow) {
        Zamowienie zamowienie = new Zamowienie();
        if (klient != null) {
            zamowienie.ustawKlienta(klient);
        }

        while (true) {
            System.out.println("\n=== MENU NOBUSHI ===");
            System.out.println("1. Pokaz menu");
            System.out.println("2. Dodaj pozycje do zamowienia");
            System.out.println("3. Pokaz moje zamowienie");
            System.out.println("4. Finalizuj zamowienie (oplac)");
            System.out.println("0. Anuluj i wroc do glownego menu");
            System.out.print("Wybierz opcje: ");

            int wybor = scanner.nextInt();
            scanner.nextLine();

            if (wybor == 0) {
                System.out.println("Zamowienie anulowane.");
                return;
            }

            switch (wybor) {
                case 1:
                    menu.wyswietlMenu();
                    break;

                case 2:
                    System.out.print("Podaj nazwe pozycji do dodania: ");
                    String nazwa = scanner.nextLine();
                    PozycjaMenu pozycja = menu.znajdzPozycjePoNazwie(nazwa);
                    if (pozycja != null) {
                        zamowienie.dodajPozycje(pozycja);
                    } else {
                        System.out.println("Nie znaleziono pozycji: " + nazwa);
                    }
                    break;

                case 3:
                    zamowienie.wyswietlZamowienie();
                    break;

                case 4:
                    if (zamowienie.pobierzPozycje().isEmpty()) {
                        System.out.println("Nie mozna oplacic pustego zamowienia.");
                    } else {
                        zamowienie.wyswietlZamowienie();
                        System.out.print("\nCzy oplacic zamowienie? (tak/nie): ");
                        String potwierdzenie = scanner.nextLine().trim().toLowerCase();
                        if (potwierdzenie.equals("tak")) {
                            zamowienie.finalizujZamowienie(klient != null ? bazaKlientow : null);
                            raport.dodajZrealizowaneZamowienie(zamowienie);
                            return;  // kończymy obsługę tego zamówienia
                        } else {
                            System.out.println("Zamowienie nieoplacone.");
                        }
                    }
                    break;

                default:
                    System.out.println("Nieprawidlowa opcja.");
            }
        }
    }

    private static void panelAdministratora(Administrator admin, Menu menu, BazaKlientow baza, Scanner scanner) {
        while (true) {
            System.out.println("\n=== PANEL ADMINISTRATORA NOBUSHI ===");
            System.out.println("1. Zarzdzaj menu");
            System.out.println("2. Zarzadzaj klientami");
            System.out.println("0. Wyloguj sie");
            System.out.print("Wybierz opcje: ");

            int wybor = scanner.nextInt();
            scanner.nextLine();

            if (wybor == 0) break;

            switch (wybor) {
                case 1:
                    admin.zarzadzajMenu(menu, scanner);
                    break;
                case 2:
                    admin.zarzadzajKlientami(baza, scanner);
                    break;
                default:
                    System.out.println("Nieprawidlowa opcja.");
            }
        }
    }
}