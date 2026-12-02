# Architektura a Struktura Aplikace: Číselné Soustavy (Number Systems)

---

## 1. Celkový Obraz

Aplikace "Číselné Soustavy" je digitální nástroj pro rychlý převod čísel a výpočet matematických výrazů mezi 6 číselnými soustavami (dvojkovou, osmičkovou, desítkovou, šestnáctkovou, římskými čísly a hebrejskou gematrií). Aplikace se skládá ze tří hlavních vrstev: obrazovek rozhraní (UI), silnice převodu a výpočtů (Logic) a datových modelů (Data).

---

## 2. Přehled Složek a Souborů

### 📁 Hlavní Balíček (`zeev.fraiman.numbersystems`)

- **Komponenty Obrazovek (Activities & Fragments):**
  - `SplashActivity`: Úvodní obrazovka s logem zobrazeným po dobu 4 sekund.
  - `LanguageActivity`: Obrazovka výběru jazyka (angličtina, ruština, ukrajinština, polština, čeština) s časovačem na 6 sekund.
  - `MainActivity`: Hlavní obrazovka-kontejner pro záložky a menu možností.
  - `ConverterFragment`: Obrazovka převodníku čísel ("All Types").
  - `CalculatorFragment`: Obrazovka kalkulačky výrazů.

- **Komponenty Jazyka a Lokalizace:**
  - `LocaleHelper`: Správa jazyka a ukládání výběru do `SharedPreferences`.

- **Komponenty Rozhraní a Dialogů:**
  - `ViewPagerAdapter`: Adapter záložek pro `ViewPager2`.
  - `CustomResultsDialog`: Vlastní dolní dialog (`BottomSheetDialog`) pro zobrazení výsledků.
  - `ResultsAdapter`: Adapter RecyclerView s tlačítkem kopírování do schránky.

---

## 3. Vztahy Mezi Částmi

Následující schéma ilustruje tok dat od zadání uživatele po zobrazení výsledku:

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

## 4. Krátký Slovníček Termínů

- **Activity:** Hlavní obrazovka nebo okno v aplikaci Android.
- **Fragment:** Nezávislý modulární blok rozhraní uvnitř Activity.
- **SharedPreferences:** Úložiště Android pro ukládání jednoduchých nastavení (např. jazyka).
- **Locale:** Objekt nastavení jazyka a regionu v systému.
