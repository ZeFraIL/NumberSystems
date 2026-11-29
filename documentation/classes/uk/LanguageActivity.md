# Детальний опис класу: LanguageActivity

#### 1. Загальна інформація
- **Ім'я класу:** `LanguageActivity`
- **Тип:** Activity (Екран вибору мови)
- **Роль у програмі:** Відображає перелік мов (англійська, російська, українська) із перемикачем RadioGroup та зворотним відліком на 6 секунд. Зберігає обрану мову в `SharedPreferences` через `LocaleHelper` і переходить до `MainActivity`.
- **Взаємодія:** Запускається з `SplashActivity` або з меню `MainActivity`.

#### 2. Змінні (Поля класу)

| Ім'я | Тип | Призначення |
|------|------|---------|
| `TIMER_SECONDS` | `int` (static final = 6) | Тривалість автопереходу в секундах |
| `selectedLanguage` | `String` | Код обраної мови ("en", "ru", "uk") |
| `secondsLeft` | `int` | Лічильник секунд для оновлення UI |

#### 3. Методи
- `onCreate()`: Інициалізація ViewBinding, зчитування поточної мови, налаштування RadioGroup, запуск таймера.
- `startCountdown()`: Таймер зворотного відліку кожну секунду оновлює `tvTimer`.
- `proceedToMain()`: Зберігає обрану мову через `LocaleHelper.setLocale()` і відкриває `MainActivity`.
