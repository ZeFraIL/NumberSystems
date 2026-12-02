# Podrobný Popis Třídy: LanguageActivity

#### 1. Obecné Informace
- **Název třídy:** `LanguageActivity`
- **Typ:** Activity (Obrazovka výběru jazyka)
- **Role v aplikaci:** Zobrazuje seznam jazyků (angličtina, ruština, ukrajinština, polština, čeština) s přepínačem RadioGroup a odpočítáváním 6 sekund. Ukládá vybraný jazyk do `SharedPreferences` přes `LocaleHelper` a přechází do `MainActivity`.
- **Interakce:** Spouští se ze `SplashActivity` nebo z menu `MainActivity`.

#### 2. Proměnné (Pola Třídy)

| Název | Typ | Účel |
|------|------|---------|
| `TIMER_SECONDS` | `int` (static final = 6) | Doba automatického přechodu v sekundách |
| `selectedLanguage` | `String` | Kód vybraného jazyka ("en", "ru", "uk", "pl", "cs") |
| `secondsLeft` | `int` | Počítadlo sekund pro aktualizaci UI |

#### 3. Metody
- `onCreate()`: Inicjalizace ViewBinding, načtení aktuálního jazyka, konfigurace RadioGroup, spuštění časovače.
- `startCountdown()`: Časovač odpočítávající aktualizuje `tvTimer` každou sekundu.
- `proceedToMain()`: Ukládá vybraný jazyk přes `LocaleHelper.setLocale()` a otevírá `MainActivity`.
