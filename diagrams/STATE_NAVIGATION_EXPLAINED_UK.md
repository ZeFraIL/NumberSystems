# Діаграма навігації станів і карта класів

## 1. Діаграма 1: Навігація та стани

```mermaid
stateDiagram-v2
    [*] --> SplashActivity : Запуск програми

    state SplashActivity {
        [*] --> LogoDisplayState
        LogoDisplayState --> LanguageActivity : Таймер 4 сек / Натискання
    }

    state LanguageActivity {
        [*] --> SelectLanguageState
        SelectLanguageState --> MainActivity : Таймер 6 сек / Натискання "Продовжити"
    }

    state MainActivity {
        [*] --> ConverterFragment : Вкладка 0 (Конвертер) за замовчуванням

        state ConverterFragment {
            [*] --> ConverterInputState
            ConverterInputState --> CustomResultsDialog : Натискання "All Types" / Коректне введення
        }

        state CalculatorFragment {
            [*] --> CalculatorInputState
            CalculatorInputState --> CustomResultsDialog : Натискання "Calculate" / Коректне введення
        }

        ConverterFragment --> CalculatorFragment : Вибір вкладки 1
        CalculatorFragment --> ConverterFragment : Вибір вкладки 0
    }

    state CustomResultsDialog {
        [*] --> ResultsDisplayState
        ResultsDisplayState --> [*] : Натискання "Done" або "X" / Закриття
    }

    MainActivity --> LanguageActivity : Вибір пункту меню "Обрати мову"
    MainActivity --> [*] : Вибір пункту меню "Вийти" / Натискання Back
```

---

## 2. Диаграма 2: Карта класів та зв'язків

```mermaid
flowchart TD
  subgraph UI["Шар: Екрани та UI"]
    SplashActivity["SplashActivity<br/>[Activity]"]
    LanguageActivity["LanguageActivity<br/>[Activity]"]
    MainActivity["MainActivity<br/>[Activity]"]
    ConverterFragment("ConverterFragment<br/>[Fragment]")
    CalculatorFragment("CalculatorFragment<br/>[Fragment]")
    CustomResultsDialog{"CustomResultsDialog<br/>[Dialog]"}
    ViewPagerAdapter[/"ViewPagerAdapter<br/>[Adapter]"/]
    ResultsAdapter[/"ResultsAdapter<br/>[Adapter]"/]
  end

  subgraph HELPERS["Шар: Допоміжні класи та рушії"]
    NumberConverter[["NumberConverter<br/>[Helper]"]]
    RomanConverter[["RomanConverter<br/>[Helper]"]]
    GematriaConverter[["GematriaConverter<br/>[Helper]"]]
    ExpressionEvaluator[["ExpressionEvaluator<br/>[Helper]"]]
    LocaleHelper[["LocaleHelper<br/>[Helper]"]]
  end

  subgraph DATA["Шар: Збереження даних"]
    SharedPreferences[("SharedPreferences<br/>[Data]")]
  end

  subgraph MODEL["Шар: Моделі даних"]
    NumeralSystem["NumeralSystem<br/>[Model]"]
    ResultItem["ResultItem<br/>[Model]"]
    ConversionResult["ConversionResult<br/>[Model]"]
    CalculatorResult["CalculatorResult<br/>[Model]"]
  end

  %% Зв'язки навігації
  SplashActivity -->|4s timer / tap| LanguageActivity
  LanguageActivity -->|6s timer / continue| MainActivity
  MainActivity -->|Hosts via ViewPager2| ViewPagerAdapter
  MainActivity -->|Menu item language| LanguageActivity
  ViewPagerAdapter -->|Creates| ConverterFragment
  ViewPagerAdapter -->|Creates| CalculatorFragment
  ConverterFragment -->|Displays| CustomResultsDialog
  CalculatorFragment -->|Displays| CustomResultsDialog

  %% Зв'язки викликів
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
