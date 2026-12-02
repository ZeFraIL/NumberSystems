# Podrobný Popis Třídy: LocaleHelper

#### 1. Obecné Informace
- **Název třídy:** `LocaleHelper`
- **Typ:** Pomocná třída (Locale & SharedPreferences Manager)
- **Role v aplikaci:** Ukládá a načítá vybraný jazyk v `SharedPreferences` ("app_language"), dynamicky aktualizuje konfiguraci `Locale` aplikace pro přizpůsobení jazyka rozhraní.
- **Metody:**
  - `getLanguage(Context context)`: Vrací uložený kód jazyka (výchozí "en").
  - `setLocale(Context context, String language)`: Ukládá kód jazyka a aktualizuje `ConfigurationContext`.
  - `applyLocale(Context context)`: Aplikuje jazyk při volání `attachBaseContext` v Activity.
