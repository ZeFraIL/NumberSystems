# Diagram Navigace Stavů a Mapa Tříd

## 1. Diagram 1: Navigace a Stavy

```mermaid
stateDiagram-v2
    [*] --> SplashActivity : Spuštění aplikace

    state SplashActivity {
        [*] --> LogoDisplayState
        LogoDisplayState --> LanguageActivity : Časovač 4 s / Klepnutí
    }

    state LanguageActivity {
        [*] --> SelectLanguageState
        SelectLanguageState --> MainActivity : Časovač 6 s / Klepnutí "Pokračovat"
    }

    state MainActivity {
        [*] --> ConverterFragment : Výchozí záložka 0 (Převodník)

        state ConverterFragment {
            [*] --> ConverterInputState
            ConverterInputState --> CustomResultsDialog : Klepnutí "All Types" / Platná data
        }

        state CalculatorFragment {
            [*] --> CalculatorInputState
            CalculatorInputState --> CustomResultsDialog : Klepnutí "Calculate" / Platná data
        }

        ConverterFragment --> CalculatorFragment : Výběr záložky 1
        CalculatorFragment --> ConverterFragment : Výběr záložky 0
    }

    state CustomResultsDialog {
        [*] --> ResultsDisplayState
        ResultsDisplayState --> [*] : Klepnutí "Done" nebo "X" / Zavření
    }

    MainActivity --> LanguageActivity : Výběr položky menu "Vybrat jazyk"
    MainActivity --> [*] : Výběr položky menu "Ukončit" / Stisknutí Back
```

---

## 2. Diagram 2: Mapa Tříd a Vztahů

```mermaid
flowchart TD
  subgraph UI["Vrstva: Obrazovky a UI"]
    SplashActivity["SplashActivity<br/>[Activity]"]
    LanguageActivity["LanguageActivity<br/>[Activity]"]
    MainActivity["MainActivity<br/>[Activity]"]
    ConverterFragment("ConverterFragment<br/>[Fragment]")
    CalculatorFragment("CalculatorFragment<br/>[Fragment]")
    CustomResultsDialog{"CustomResultsDialog<br/>[Dialog]"}
    ViewPagerAdapter[/"ViewPagerAdapter<br/>[Adapter]"/]
    ResultsAdapter[/"ResultsAdapter<br/>[Adapter]"/]
  end

  subgraph HELPERS["Vrstva: Pomocné Třídy a Silnice"]
    NumberConverter[["NumberConverter<br/>[Helper]"]]
    RomanConverter[["RomanConverter<br/>[Helper]"]]
    GematriaConverter[["GematriaConverter<br/>[Helper]"]]
    ExpressionEvaluator[["ExpressionEvaluator<br/>[Helper]"]]
    LocaleHelper[["LocaleHelper<br/>[Helper]"]]
  end

  subgraph DATA["Vrstva: Ukládání Dat"]
    SharedPreferences[("SharedPreferences<br/>[Data]")]
  end

  subgraph MODEL["Vrstva: Datové Modely"]
    NumeralSystem["NumeralSystem<br/>[Model]"]
    ResultItem["ResultItem<br/>[Model]"]
    ConversionResult["ConversionResult<br/>[Model]"]
    CalculatorResult["CalculatorResult<br/>[Model]"]
  end

  %% Vztahy navigace
  SplashActivity -->|4s timer / tap| LanguageActivity
  LanguageActivity -->|6s timer / continue| MainActivity
  MainActivity -->|Hosts via ViewPager2| ViewPagerAdapter
  MainActivity -->|Menu item language| LanguageActivity
  ViewPagerAdapter -->|Creates| ConverterFragment
  ViewPagerAdapter -->|Creates| CalculatorFragment
  ConverterFragment -->|Displays| CustomResultsDialog
  CalculatorFragment -->|Displays| CustomResultsDialog

  %% Vztahy volání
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
