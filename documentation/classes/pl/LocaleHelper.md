# Szczegółowy Opis Klasy: LocaleHelper

#### 1. Informacje Ogólne
- **Nazwa klasy:** `LocaleHelper`
- **Typ:** Klasa pomocnicza (Locale & SharedPreferences Manager)
- **Rola w aplikacji:** Przechowuje i odczytuje wybrany język w `SharedPreferences` ("app_language"), dynamicznie aktualizuje konfigurację `Locale` aplikacji w celu dostosowania języka interfejsu.
- **Metody:**
  - `getLanguage(Context context)`: Zwraca zapisany kod języka (domyślnie "en").
  - `setLocale(Context context, String language)`: Zapisuje kod języka i aktualizuje `ConfigurationContext`.
  - `applyLocale(Context context)`: Stosuje język przy wywołaniu `attachBaseContext` w Activity.
