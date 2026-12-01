# Architektura i Struktura Aplikacji: Systemy Liczbowe (Number Systems)

---

## 1. Ogólny Obraz

Aplikacja "Systemy Liczbowe" to cyfrowe narzędзие do szybkiego przeliczania liczb i obliczania wyrażeń matematycznych między 6 systemami liczbowymi (dwójkowym, ósemkowym, dziesiętnym, szesnastkowym, cyframi rzymskimi i gematrią hebrajską). Aplikacja składa się z trzech głównych warstw: ekranów interfejsu (UI), silnika konwersji i obliczeń (Logic) oraz modeli danych (Data).

---

## 2. Przegląd Folderów i Plików

### 📁 Główny Pakiet (`zeev.fraiman.numbersystems`)

- **Komponenty Ekranów (Activities & Fragments):**
  - `SplashActivity`: Ekran startowy z logo wyświetlanym przez 4 sekundy.
  - `LanguageActivity`: Ekran wyboru języka (angielski, rosyjski, ukraiński, polski) z zegarem na 6 sekund.
  - `MainActivity`: Główny ekran-kontener dla zakładek i menu opcji.
  - `ConverterFragment`: Ekran konwertera liczb ("All Types").
  - `CalculatorFragment`: Ekran kalkulatora wyrażeń.

- **Komponenty Języka i Lokalizacji:**
  - `LocaleHelper`: Zarządzanie językiem i zapisywanie wyboru w `SharedPreferences`.

- **Komponenty Interfejsu i Okien:**
  - `ViewPagerAdapter`: Adapter zakładek dla `ViewPager2`.
  - `CustomResultsDialog`: Dedykowane okno dolne (`BottomSheetDialog`) do wyświetlania wyników.
  - `ResultsAdapter`: Adapter RecyclerView z przyciskiem kopiowania do schowka.

---

## 3. Relacje Między Częściami

Poniższy schemat ilustruje przepływ danych od wprowadzania danych przez użytkownika do wyświetlenia wyniku:

```
[SplashActivity] ──(4s)──> [LanguageActivity] ──(6s)──> [MainActivity]
                                                               │
                                                       [ConverterFragment]
                                                               │
                                                      [NumberConverter]
                                                               │
                                                    [CustomResultsDialog]
```

---

## 4. Krótki Słowniczek

- **Activity:** Główny ekran lub okno w aplikacji Android.
- **Fragment:** Niezależny modułowy blok interfejsu wewnątrz Activity.
- **SharedPreferences:** Magazyn pamięci Android do zapisywania prostych ustawień (np. języka).
- **Locale:** Obiekt ustawień języka i regionu w systemie.
