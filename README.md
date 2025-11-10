# FiniteAutomatonProject

Проєкт демонструє роботу детермінованого скінченого автомата, який розпізнає наявність підрядка «TEST» у вхідному рядку.

## Вимоги

- JDK 17 (перевірено на OpenJDK 17)
- Maven 3.9.x або новіший

## Збірка та тести

```bash
mvn clean test
```

Команда виконує компіляцію та запускає параметризовані unit-тести (JUnit 5).

## Запуск програми

```bash
mvn clean package
java -cp target/FiniteAutomatonProject-1.0-SNAPSHOT.jar FiniteAutomatonProject.Main "abcTESTabc"
```

У якості аргументу передайте рядок, який потрібно перевірити. Програма виведе кінцевий стан автомата та інформацію, чи містить рядок слово «TEST».

## Структура проєкту

- `src/main/java/FiniteAutomatonProject/FiniteAutomaton.java` — реалізація автомата.
- `src/main/java/FiniteAutomatonProject/Main.java` — точка входу для демонстрації.
- `src/test/java/FiniteAutomatonProject/FiniteAutomatonTest.java` — параметризовані тести.

