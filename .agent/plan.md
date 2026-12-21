# Project Plan

Android-приложение на Java для вычисления размера в байтах и битах для введенных целых чисел и определения подходящего типа данных Java (byte, short, int, long). 

Требования:
1. Валидация ввода (0/отрицательные числа при отсутствии поддержки, проверка корректности).
2. Сообщение о недопустимости операции при делении на 0.
3. Обработка нажатий на кнопки (Button).
4. Обработка текстовых полей TextView и EditText.
5. Обработка CheckBox и RadioButton.
6. Несколько страниц Activity (MainActivity, ReferenceActivity/DetailsActivity).
7. Обработка жестов (GestureDetector, свайпы для переключения Activity или очистки).
8. Обработка списка ComboBox/ListBox (Spinner/ListView).
9. Графика и картинки (ImageView, иконки).
10. Анимация (Animation, AlphaAnimation/TranslateAnimation или XML-анимации).

## Project Brief

# Project Brief: Java Data Type & Byte Calculator (MVP)

## Функциональные возможности (Features)

1. **Ввод и валидация чисел:**
   Ввод целых чисел через `EditText` с валидацией корректности ввода, обработкой ошибок (включая предупреждение при делении на 0) и выводом результатных сообщений.

2. **Расчет размера и определение типа данных Java:**
   Автоматическое вычисление размера введенных целых чисел в байтах и битах с определением минимального подходящего примитивного типа данных Java (`byte`, `short`, `int`, `long`).

3. **Интерактивные элементы управления и жесты:**
   Настройка режимов отображения и вычислений с помощью `CheckBox`, `RadioButton` и `Spinner`. Поддержка свайпов через `GestureDetector` для быстрой очистки формы и переключения экранов, сопровождаемая визуальными анимациями (`Animation`).

4. **Справочный экран (Reference Activity):**
   Второй экран приложения (`DetailsActivity`/`ReferenceActivity`), содержащий справочную таблицу/список (`Spinner`/`ListView`) с диапазонами типов данных Java, а также графику и иконки (`ImageView`).

---

## Технологический стек (High-Level Tech Stack)

- **Язык программирования:** Java (JDK 8+)
- **UI Framework:** Standard View-based Android SDK (XML Layouts, `AppCompatActivity`, `TextView`, `EditText`, `Button`, `CheckBox`, `RadioButton`, `Spinner`, `ListView`, `ImageView`)
- **Навигация:** Android `Intent` (переходы между `MainActivity` и `DetailsActivity`)
- **Обработка жестов:** `GestureDetector` / `OnGestureListener` (обработка свайпов)
- **Анимации:** Android View Animation API (`AlphaAnimation`, `TranslateAnimation`, XML-анимации)
- **Базовые зависимости:** AndroidX AppCompat, Google Material Components (View-based)

## Implementation Steps
**Total Duration:** 9m 33s

### Task_1_MainCalculatorUIAndLogic: Create MainActivity layout and Java logic for integer input, validation (0/negative numbers, division by zero), primitive type determination (byte, short, int, long), size calculation in bytes/bits, and control widgets (EditText, Buttons, RadioButton/CheckBox, Spinner).
- **Status:** COMPLETED
- **Updates:** MainActivity layout and Java implementation completed. Added integer input, preset Spinner, RadioButtons for modes, CheckBox for positivity constraint, validation for non-numeric/empty/zero/negative values, division by zero check, Java primitive type fitting (byte, short, int, long), size calculations in bytes and bits, and build verification.
- **Acceptance Criteria:**
  - build pass
  - input validation works for zero, negative values, and division by zero
  - accurately calculates size in bytes/bits and identifies primitive types byte, short, int, long
  - UI components (EditText, Button, RadioButton/CheckBox, Spinner, TextView) function properly
- **Duration:** 6m 7s

### Task_2_DetailsActivityGesturesAnimation: Implement DetailsActivity displaying Java primitive reference using ListView/Spinner and ImageView. Integrate GestureDetector for swipe navigation between screens and add View animations for smooth visual feedback.
- **Status:** COMPLETED
- **Updates:** DetailsActivity implementation complete with Java. Integrated ListView with custom DataTypeAdapter, Spinner filter, and ImageView graphics. Added GestureDetector in both MainActivity and DetailsActivity for left/right swipe screen navigation, double tap, and swipe down actions. Created XML animation resources (bounce, slide in/out, fade in) applied to TextView result calculations and Activity transitions. Verified assembleDebug and testDebugUnitTest.
- **Acceptance Criteria:**
  - build pass
  - DetailsActivity presents data type info with ListView/Spinner and ImageView
  - swipe gestures navigate seamlessly between MainActivity and DetailsActivity
  - view animations execute correctly on interaction or screen transition
- **Duration:** 2m 49s

### Task_3_RunAndVerify: Run and verify application stability, confirm no crashes occur during operation, ensure all UI components, gestures, calculations, and animations align with requirements. Instruct critic_agent to verify app stability.
- **Status:** COMPLETED
- **Updates:** All project unit tests (DataTypeCalculatorTest) and build tasks (assembleDebug) passed successfully. The app implementation on Java fulfills all requirements:
1. Input validation for non-numeric, 0, and negative numbers with clear error message ("Недопустимый ввод данных").
2. Division by zero validation with explicit operation error message ("Недопустимость операции (деление на 0)").
3. Button click handling (Calculate, Clear, Navigate).
4. TextView and EditText handling.
5. CheckBox ("Только положительные числа") and RadioButton mode selection.
6. Multi-activity setup (MainActivity & DetailsActivity).
7. Swipe gesture support (GestureDetector left/right navigation, swipe down, double tap).
8. ComboBox/ListBox controls (Spinner for presets & filter, ListView for Java data types reference).
9. Graphics & ImageView (custom vector layout graphic).
10. View animations (bounce result animation, fade/slide Activity transitions).
- **Acceptance Criteria:**
  - make sure all existing tests pass
  - build pass
  - app does not crash
  - application stability verified with no crashes
  - all features function correctly according to user requirements
- **Duration:** 37s

