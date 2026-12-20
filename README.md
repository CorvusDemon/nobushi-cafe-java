# Nobushi — System Zarządzania Kawiarnią

Projekt **Nobushi** to aplikacja konsolowa w języku Java służąca do kompleksowego zarządzania kawiarnią/restauracją. System obsługuje zarówno klientów (gości i stałych), jak i administratorów, oferując funkcjonalności od przeglądania menu po generowanie raportów sprzedaży.

---

## 🚀 Kluczowe Funkcje

### Dla Klientów / Gości
- Przeglądanie menu z podziałem na kategorie (jedzenie, napoje, desery)
- Składanie zamówień
- System kart lojalnościowych z automatycznym naliczaniem punktów
- Rabaty zależne od poziomu posiadanych punktów (5%, 10%, 15%)

### Dla Administratorów
- Pełne zarządzanie menu (dodawanie, edycja, usuwanie pozycji)
- Zarządzanie bazą stałych klientów
- Generowanie raportów sprzedaży
- Zabezpieczony panel logowania

---

## 🛠️ Struktura Projektu

| Plik w `src/` | Rola |
|---|---|
| `KawiarniaApp.java` | Główna klasa uruchomieniowa i pętla menu |
| `Administrator.java` | Logika panelu administratora |
| `Menu.java` | Zarządzanie listą pozycji menu |
| `PozycjaMenu.java` | Klasa bazowa pozycji menu |
| `PozycjaJedzenie.java` | Specjalizacja pozycji dla kategorii jedzenie |
| `PozycjaNapoj.java` | Specjalizacja pozycji dla kategorii napoje |
| `PozycjaDeser.java` | Specjalizacja pozycji dla kategorii desery |
| `Klient.java` | Model klienta i karty lojalnościowej |
| `BazaKlientow.java` | Zapis i odczyt bazy stałych klientów |
| `Zamowienie.java` | Obsługa koszyka i realizacji zamówień |
| `RaportSprzedazy.java` | Generowanie statystyk sprzedaży |
| `Data/klienci.txt` | Plik przechowujący dane stałych klientów |

---

## 📁 Przechowywanie Danych

- Dane klientów stałych zapisywane są w pliku `src/Data/klienci.txt` (względna ścieżka `Data/klienci.txt` przy uruchomieniu z katalogu `src/`).
- Menu przechowywane jest w pamięci podczas działania programu.

---

## ▶️ Uruchomienie

1. Upewnij się, że masz zainstalowaną Javę (JDK).
2. Przejdź do katalogu ze źródłami i skompiluj wszystkie pliki `.java`:

```bash
cd src
javac *.java
```

3. Uruchom główną klasę:

```bash
java KawiarniaApp
```

---

## 🔐 Dane Logowania Administratorskiego (Demo)

- **Login:** `admin`
- **Hasło:** `nobushi123`

---

## 📊 Raporty

Administrator może generować raporty sprzedaży zawierające:
- Liczbę zrealizowanych zamówień
- Łączną kwotę brutto i netto
- Sumę udzielonych rabatów
- Średnią wartość zamówienia

---

Projekt demonstruje zastosowanie zasad programowania obiektowego, dziedziczenia, obsługi plików i interfejsu użytkownika w środowisku konsolowym.

## 📄 Licencja

Projekt udostępniony na licencji [MIT](./LICENSE).
