# Football World Cup Score Board

Prosta biblioteka napisana w Javie, która przechowuje w pamięci aktualnie rozgrywane mecze i ich wyniki.

## Co można zrobić

- rozpocząć nowy mecz z wynikiem `0-0`,
- zaktualizować wynik trwającego meczu,
- zakończyć mecz i usunąć go z tablicy wyników,
- pobrać podsumowanie wszystkich trwających meczów.

Podsumowanie jest sortowane malejąco po łącznej liczbie bramek. Jeżeli kilka meczów ma taki sam łączny wynik, wyżej znajduje się mecz rozpoczęty później.

## Przykład użycia

```java
FootballWorldCupScoreBoard scoreBoard = new FootballWorldCupScoreBoard();

scoreBoard.startGame("Mexico", "Canada");
scoreBoard.updateScore("Mexico", "Canada", 0, 5);

List<GameModel> summary = scoreBoard.getSummary();

scoreBoard.finishGame("Mexico", "Canada");
```

Projekt jest biblioteką, dlatego nie zawiera klasy z metodą `main`. Punktem wejścia jest publiczna klasa `FootballWorldCupScoreBoard`.

## Przyjęte założenia

- Nazwy drużyn nie mogą być puste ani mieć wartości `null`.
- Drużyna nie może grać sama ze sobą.
- Wynik nie może być ujemny.
- Jedna drużyna może brać udział tylko w jednym trwającym meczu.
- Nie można ponownie rozpocząć meczu, który już trwa.
- Aktualizacja lub zakończenie nieistniejącego meczu kończy się wyjątkiem.
- Dane są przechowywane wyłącznie w pamięci i nie są współdzielone pomiędzy instancjami tablicy wyników.

## Struktura projektu

- `application` zawiera komendy, interfejs zapytań i model zwracany przez bibliotekę,
- `domain` zawiera logikę biznesową i osobne przypadki użycia,
- `repository` odpowiada za przechowywanie danych w pamięci,
- `common.exception` zawiera wyjątki walidacyjne i biznesowe,
- `FootballWorldCupScoreBoard` udostępnia proste publiczne API biblioteki.

Nie używałem Springa, bazy danych ani żadnego innego frameworka, ponieważ nie są potrzebne do realizacji tego zadania.

## Uruchomienie testów

```shell
mvn clean test
```
