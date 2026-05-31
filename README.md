Лабораторная работа №16: Интеграция Java и C++ через JNI (Java Native Interface)
Реализация порогового фильтра (Threshold Filter) для массива вещественных чисел двумя способами: на чистом Java и на C++ через механизм JNI, с автоматическим тестированием и CI/CD.

🚀 Стек технологий
Java 21

C++ (Clang++ / GCC)

Gradle (сборка и тестирование)

JUnit 5 (модульное тестирование)

GitHub Actions (автоматический CI конвейер)

📂 Структура проекта
src/main/java/.../Calculator.java — реализация фильтра на Java.

src/main/java/.../NativeCalculator.java — класс-обёртка для вызова C++ библиотеки.

native/nativecalc.cpp — исходный код библиотеки на C++.

src/test/java/.../CalculatorTest.java — JUnit 5 тесты для сравнения результатов.

.github/workflows/ci.yml — конфигурация GitHub Actions.

💻 Логика работы (Пороговый фильтр)
Алгоритм принимает массив чисел double[] и пороговое значение threshold. Если элемент массива больше или равен порогу, он заменяется на 1, иначе — на 0.

Сравнение реализаций:
Java (Calculator.java): Классический проход по массиву в цикле.

C++ (nativecalc.cpp): Прямая работа с памятью JVM через функции GetDoubleArrayElements и SetIntArrayRegion, минимизирующая накладные расходы при обработке данных.
