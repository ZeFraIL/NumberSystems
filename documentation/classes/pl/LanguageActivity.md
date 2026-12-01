# Szczegółowy Opis Klasy: LanguageActivity

#### 1. Informacje Ogólne
- **Nazwa klasy:** `LanguageActivity`
- **Typ:** Activity (Ekran wyboru języka)
- **Rola w aplikacji:** Wyświetla listę języków (angielski, rosyjski, ukraiński, polski) z przełącznikiem RadioGroup i odliczaniem 6 sekund. Zapisuje wybrany język w `SharedPreferences` przez `LocaleHelper` i przechodzi do `MainActivity`.
- **Interakcje:** Uruchamiana ze `SplashActivity` lub z menu `MainActivity`.

#### 2. Zmienne (Pola Klasy)

| Nazwa | Typ | Przeznaczenie |
|------|------|---------|
| `TIMER_SECONDS` | `int` (static final = 6) | Czas automatycznego przejścia w sekundach |
| `selectedLanguage` | `String` | Kod wybranego języka ("en", "ru", "uk", "pl") |
| `secondsLeft` | `int` | Licznik sekund do aktualizacji UI |

#### 3. Metody
- `onCreate()`: Inicjalizacja ViewBinding, odczyt aktualnego języka, konfiguracja RadioGroup, uruchomienie zegara.
- `startCountdown()`: Zegar odliczający aktualizuje `tvTimer` co sekundę.
- `proceedToMain()`: Zapisuje wybrany język przez `LocaleHelper.setLocale()` i otwiera `MainActivity`.
