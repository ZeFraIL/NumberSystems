# Diagram Nawigacji Stanów i Mapa Klas

## 1. Diagram 1: Nawigacja i Stany

```mermaid
stateDiagram-v2
    [*] --> SplashActivity : Uruchomienie aplikacji

    state SplashActivity {
        [*] --> LogoDisplayState
        LogoDisplayState --> LanguageActivity : Zegar 4 sek / Kliknięcie
    }

    state LanguageActivity {
        [*] --> SelectLanguageState
        SelectLanguageState --> MainActivity : Zegar 6 sek / Kliknięcie "Kontynuuj"
    }

    state MainActivity {
        [*] --> ConverterFragment : Domyślnie zakładka 0 (Konwerter)

        state ConverterFragment {
            [*] --> ConverterInputState
            ConverterInputState --> CustomResultsDialog : Kliknięcie "All Types" / Prawidłowe dane
        }

        state CalculatorFragment {
            [*] --> CalculatorInputState
            CalculatorInputState --> CustomResultsDialog : Kliknięcie "Calculate" / Prawidłowe dane
        }

        ConverterFragment --> CalculatorFragment : Wybór zakładki 1
        CalculatorFragment --> ConverterFragment : Wybór zakładki 0
    }

    state CustomResultsDialog {
        [*] --> ResultsDisplayState
        ResultsDisplayState --> [*] : Kliknięcie "Done" lub "X" / Zamknięcie
    }

    MainActivity --> LanguageActivity : Wybór opcji menu "Wybierz język"
    MainActivity --> [*] : Wybór opcji menu "Zamknij" / Naciśnięcie Back
```

---

## 2. Diagram 2: Mapa Klas i Relacji

```mermaid
flowchart TD
  subgraph UI["Warstwa: Ekrany i UI"]
    SplashActivity["SplashActivity<br/>[Activity]"]
    LanguageActivity["LanguageActivity<br/>[Activity]"]
    MainActivity["MainActivity<br/>[Activity]"]
    ConverterFragment("ConverterFragment<br/>[Fragment]")
    CalculatorFragment("CalculatorFragment<br/>[Fragment]")
    CustomResultsDialog{"CustomResultsDialog<br/>[Dialog]"}
    ViewPagerAdapter[/"ViewPagerAdapter<br/>[Adapter]"/]
    ResultsAdapter[/"ResultsAdapter<br/>[Adapter]"/]
  end

  subgraph HELPERS["Warstwa: Klasy Pomocnicze i Silniki"]
    NumberConverter[["NumberConverter<br/>[Helper]"]]
    RomanConverter[["RomanConverter<br/>[Helper]"]]
    GematriaConverter[["GematriaConverter<br/>[Helper]"]]
    ExpressionEvaluator[["ExpressionEvaluator<br/>[Helper]"]]
    LocaleHelper[["LocaleHelper<br/>[Helper]"]]
  end

  subgraph DATA["Warstwa: Przechowywanie Danych"]
    SharedPreferences[("SharedPreferences<br/>[Data]")]
  end

  subgraph MODEL["Warstwa: Modele Danych"]
    NumeralSystem["NumeralSystem<br/>[Model]"]
    ResultItem["ResultItem<br/>[Model]"]
    ConversionResult["ConversionResult<br/>[Model]"]
    CalculatorResult["CalculatorResult<br/>[Model]"]
  end

  %% Relacje nawigacji
  SplashActivity -->|4s timer / tap| LanguageActivity
  LanguageActivity -->|6s timer / continue| MainActivity
  MainActivity -->|Hosts via ViewPager2| ViewPagerAdapter
  MainActivity -->|Menu item language| LanguageActivity
  ViewPagerAdapter -->|Creates| ConverterFragment
  ViewPagerAdapter -->|Creates| CalculatorFragment
  ConverterFragment -->|Displays| CustomResultsDialog
  CalculatorFragment -->|Displays| CustomResultsDialog

  %% Relacje wywołań
  LanguageActivity -.->|Saves/loads locale| LocaleHelper
  MainActivity -.->|Applies locale| LocaleHelper
  LocaleHelper ==>|Saves app_language| SharedPreferences
  ConverterFragment -.->|Calls convertAll| NumberConverter
  CalculatorFragment -.->|Calls evaluate| ExpressionEvaluator

  %% ClassDef
  classDef activity fill:#DBEAFE,stroke:#1E40AF,stroke-width:3px
  classDef fragment fill:#DCFCE7,stroke:#15803D,stroke-width:2px
  classDef dialog fill:#EDE9FE,stroke:#6D28D9,stroke-width:2px
  classDef model fill:#FEF9C3,stroke:#A16207,stroke-width:2px
  classDef data fill:#FCE7F3,stroke:#BE185D,stroke-width:2px
  classDef adapter fill:#FFEDD5,stroke:#C2410C,stroke-width:2px
  classDef helper fill:#F3F4F6,stroke:#6B7280,stroke-width:2px,stroke-dasharray:5 5

  class SplashActivity,LanguageActivity,MainActivity activity
  class ConverterFragment,CalculatorFragment fragment
  class CustomResultsDialog dialog
  class ResultItem,NumeralSystem,ConversionResult,CalculatorResult model
  class ViewPagerAdapter,ResultsAdapter adapter
  class NumberConverter,RomanConverter,GematriaConverter,ExpressionEvaluator,LocaleHelper helper
  class SharedPreferences data
```
