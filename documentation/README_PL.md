# 📱 Dokumentacja Aplikacji Android (Poziom 10/10) — Systemy Liczbowe (Number Systems)

### 🧾 Informacje Ogólne
- **Nazwa projektu:** Systemy Liczbowe (Number Systems)
- **Autor(zy):** Zeev Fraiman
- **Data:** Luty 2025
- **Język:** Java
- **Środowisko programistyczne:** Android Studio
- **Wersja Androida (minSdk / targetSdk):** minSdk: 28 / targetSdk: 37 / compileSdk: 37

---

### 🎯 Cel Projektu
- **Jaki problem rozwiązuje aplikacja:** Szybkie i dokładne przeliczanie liczb oraz obliczanie wyrażeń matematycznych w 6 różnych systemach liczbowych i formach zapisu: dwójkowym (2), ósemkowym (8), dziesiętnym (10), szesnastkowym (16), liczbach rzymskich (I, IV, IX...) oraz literach alfabetu hebrajskiego (gematria: א', ט"ו, תשפ"ד).
- **Dlaczego ten problem jest ważny:** Ręczne przeliczanie liczb między różnymi systemami, zwłaszcza niepozycyjnymi (liczby rzymskie i gematria), jest skomplikowane i podatne na błędy. Aplikacja zapewnia jednolite, szybkie i precyzyjne narzędzie.
- **Grupa docelowa:** Uczniowie, studenci kierunków ścisłych, nauczyciele, badacze i wszyscy pracujący z różnymi reprezentacjami liczb, gematrią i liczbami rzymskimi.

---

### 📌 Wymagania Aplikacji

**Wymagania Funkcjonalne**
- **Ekran Startowy (Splash Screen):** Wyświetlanie logo aplikacji (`logo.png`) przez 4 sekundy z możliwością kliknięcia w celu natychmiastowego przejścia.
- **Ekran Wyboru Języka (LanguageActivity):** Automatyczne przejście po Splash Screen z wyborem języka (angielski, rosyjski, ukraiński, polski) oraz zegarem automatycznego przejścia ustawionym na 6 sekund. Zapamiętywanie wyboru w `SharedPreferences` oraz możliwość zmiany języka w dowolnym momencie z poziomu menu.
- **Konwersja na Wszystkie Systemy ("All Types"):** Wybór źródłowego systemu liczbowego za pomocą RadioGroup, wprowadzanie liczby oraz walidacja danych wejściowych w zakresie od 1 do 3999.
- **Kalkulator Wyrażeń ("Calculator"):** Wybór systemu liczbowego, wprowadzanie prostego wyrażenia (dodawanie `+`, odejmowanie `-`, mnożenie `*`), sprawdzanie danych i obliczanie wyniku.
- **Dostosowane Okno Wyników (Custom BottomSheetDialog):** Wyświetlanie wyników we wszystkich 6 systemach w eleganckim oknie modalnym Material 3.
- **Kopiowanie Jednym Kliknięciem:** Przycisk kopiowania uzyskanych wyników do schowka (Clipboard).
- **Menu Opcji (Options Menu):** Pozycje "Wybierz język" i "Zamknij aplikację" w menu Toolbar.

**Wymagania Niefunkcjonalne**
- **Wydajność:** Natychmiastowe obliczenia w pamięci bez opóźnień z wykorzystaniem pośredniej reprezentacji dziesiętnej (Intermediate Representation).
- **Użyteczność (Usability):** Nowoczesny, przejrzysty interfejs Material Design 3 wykorzystujący View Binding oraz ViewPager2 z TabLayout.
- **Niezawodność (Reliability):** Ścisła kontrola zakresu danych wejściowych (1–3999), obsługa błędów i pełny podsystem testów jednostkowych (Unit Tests).

---

### 🧠 Architektura Ogólna
- **Wybrane Podejście:** Architektura modułowa oparta na kontrolerach i komponentach UI (View-Controller) z wykorzystaniem wzorca **Intermediate Representation (IR)**.
- **Dlaczego wybrano to podejście:** Wykorzystanie centralnej liczby dziesiętnej (`long`) eliminuje konieczność pisania $6 \times 6 = 36$ oddzielnych metod konwersji.
- **Główne Komponenty Systemu:**
  1. **Warstwa UI:** `SplashActivity`, `LanguageActivity`, `MainActivity`, `ConverterFragment`, `CalculatorFragment`, `CustomResultsDialog`, `ResultsAdapter`.
  2. **Warstwa Logiki i Języka:** `NumberConverter`, `RomanConverter`, `GematriaConverter`, `ExpressionEvaluator`, `LocaleHelper`.
  3. **Warstwa Danych i Modeli:** `NumeralSystem`, `ConversionResult`, `CalculatorResult`, `ResultItem`.

---

### 🧩 Diagram UML

```
[SplashActivity] ──(4s)──> [LanguageActivity] ──(6s / click)──> [MainActivity]
                                                                        │
                                                                [ViewPager2 Adapter]
                                                                ┌───────┴───────┐
                                                                ▼               ▼
                                                       [ConverterFragment] [CalculatorFragment]
                                                                │               │
                                                                └───────┬───────┘
                                                                        ▼
                                                               [NumberConverter]
                                                            ┌───────────┼───────────┐
                                                            ▼           ▼           ▼
                                                     [RomanConverter] [GematriaConverter] [ExpressionEvaluator]
                                                            └───────────┬───────────┘
                                                                        ▼
                                                            [CustomResultsDialog]
                                                                        │
                                                                [ResultsAdapter]
```

---

### 🧪 Testowanie (Testing)
- **Testy Jednostkowe:** Napisane w pliku `ConverterUnitTest.java`. Wszystkie 6 testów kończy się sukcesem.
