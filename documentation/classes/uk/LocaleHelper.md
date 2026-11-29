# Детальний опис класу: LocaleHelper

#### 1. Загальна інформація
- **Ім'я класу:** `LocaleHelper`
- **Тип:** Службовий клас (Locale & SharedPreferences Manager)
- **Роль у програмі:** Зберігає та зчитує обрану мову в `SharedPreferences` ("app_language"), динамічно оновлює конфігурацію `Locale` додатка для адаптації під мову інтерфейсу.
- **Методи:**
  - `getLanguage(Context context)`: Повертає збережений код мови (за замовчуванням "en").
  - `setLocale(Context context, String language)`: Зберігає код мови та оновлює `ConfigurationContext`.
  - `applyLocale(Context context)`: Застосовує мову при виклику `attachBaseContext` в Activity.
