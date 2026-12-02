# 📱 Dokumentace Aplikace Android (Úroveň 10/10) — Číselné Soustavy (Number Systems)

### 🧾 Obecné Informace
- **Název projektu:** Číselné Soustavy (Number Systems)
- **Autor(i):** Zeev Fraiman
- **Datum:** Únor 2025
- **Jazyk:** Java
- **Vývojové prostředí:** Android Studio
- **Verze Androidu (minSdk / targetSdk):** minSdk: 28 / targetSdk: 37 / compileSdk: 37

---

### 🎯 Účel Projektu
- **Jaký problém aplikace řeší:** Rychlý a přesný převod čísel a výpočet matematických výrazů v 6 různých číselných soustavách a formách zápisu: dvojkové (2), osmičkové (8), desítkové (10), šestnáctkové (16), římských číslech (I, IV, IX...) a písmenech hebrejské abecedy (gematrie: א', ט"ו, תשפ"ד).
- **Proč je tento problém důležitý:** Ruční převod čísel mezi různými soustavami, zejména nepozičními (římská čísla a gematrie), je složitý a náchylný k chybám. Aplikace poskytuje jednotný, rychlý a přesný nástroj.
- **Cílová skupina:** Žáci, studenti přírodovědných a technických oborů, učitelé, výzkumníci a všichni, kdo pracují s různými reprezentacemi čísel, gematrií a římskými čísly.

---

### 📌 Požadavky Aplikace

**Funkční Požadavky**
- **Úvodní Obrazovka (Splash Screen):** Zobrazení loga aplikace (`logo.png`) po dobu 4 sekund s možností klepnutí pro okamžitý přechod.
- **Obrazovka Výběru Jazyka (LanguageActivity):** Automatický přechod po Splash Screen s výběrem jazyka (angličtina, ruština, ukrajinština, polština, čeština) a časovačem automatického přechodu nastaveným na 6 sekund. Ukládání výběru do `SharedPreferences` a možnost změny jazyka kdykoliv z menu.
- **Převod do Všech Soustav ("All Types"):** Výběr zdrojové číselné soustavy pomocí RadioGroup, zadání čísla a validace vstupních dat v rozsahu od 1 do 3999.
- **Kalkulačka Výrazů ("Calculator"):** Výběr číselné soustavy, zadání jednoduchého výrazu (sčítání `+`, odčítání `-`, násobení `*`), kontrola dat a výpočet výsledku.
- **Vlastní Dialog Výsledků (Custom BottomSheetDialog):** Zobrazení výsledků ve všech 6 soustavách v elegantním modálním okně Material 3.
- **Kopírování Jedním Klepnutím:** Tlačítko kopírování získaných výsledků do schránky (Clipboard).
- **Menu Možností (Options Menu):** Položky "Vybrat jazyk" a "Ukončit aplikaci" v menu Toolbar.

**Nefunkční Požadavky**
- **Výkon:** Okamžité výpočty v paměti bez zpoždění s využitím nepřímé desítkové reprezentace (Intermediate Representation).
- **Použitelnost (Usability):** Moderní, přehledné rozhraní Material Design 3 využívající View Binding a ViewPager2 s TabLayout.
- **Spolehlivost (Reliability):** Přísná kontrola rozsahu vstupních dat (1–3999), ošetření chyb a úplný podsystém jednotkových testů (Unit Tests).

---

### 🧠 Celková Architektura
- **Zvolený Přístup:** Modulární architektura založená na kontrolerech a komponentách UI (View-Controller) s využitím vzoru **Intermediate Representation (IR)**.
- **Proč byl zvolen tento přístup:** Využití centrálního desítkového čísla (`long`) eliminuje nutnost psát $6 \times 6 = 36$ samostatných metod převodu.
- **Hlavní Komponenty Systému:**
  1. **Vrstva UI:** `SplashActivity`, `LanguageActivity`, `MainActivity`, `ConverterFragment`, `CalculatorFragment`, `CustomResultsDialog`, `ResultsAdapter`.
  2. **Vrstva Logiky a Jazyka:** `NumberConverter`, `RomanConverter`, `GematriaConverter`, `ExpressionEvaluator`, `LocaleHelper`.
  3. **Vrstva Dat a Modelů:** `NumeralSystem`, `ConversionResult`, `CalculatorResult`, `ResultItem`.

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

### 🧪 Testování (Testing)
- **Jednotkové Testy:** Napsané v souboru `ConverterUnitTest.java`. Všech 6 testů probíhá úspěšně.
