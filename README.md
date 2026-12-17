# Практические работы по Android

Один проект Android Studio содержит шесть независимых приложений. Каждому уникальному документу Word соответствует один модуль. Все шесть APK можно установить одновременно.

| Документ | Конфигурация запуска | Папка | Что проверить |
|---|---|---|---|
| Модуль 2, задания 1–5 | М2 · 01–05 · Основы Compose | `module2/basics` | Приветствие, стили текста, кнопка и инициалы. Три конфигурации HelloPreview доступны в Exercises.kt. |
| Модуль 2, задания 6–9 | М2 · 06–09 · Контакты и трекер воды | `module2/water` | Векторные изображения, контакты и трекер воды. Завершите день после шести нажатий «+250 мл», затем завершите следующий день без воды. |
| Модуль 2, задание 10 | М2 · 10 · Корзина | `module2/cart` | Корзина, пересчёт суммы, бесплатная доставка свыше 500 рублей и удаление последнего товара. |
| Модуль 3, задания 1–2 | М3 · 01–02 · LazyColumn и тема | `module3/cards` | LazyColumn из 1000 карточек, видимый диапазон, оформление Material 3 и шрифт Manrope. |
| Модуль 3, задания 3–6 | М3 · 03–06 · Счётчик и навигация | `module3/counter` | Нажмите «+1», откройте «Подробнее», поверните экран. При ширине от 600 dp видны две колонки. В Logcat используйте фильтр `tag:CounterLifecycle`. |
| Модуль 3, задания 7–8 | М3 · 07–08 · Список задач | `module3/tasks` | TodoList с тремя задачами из assets/todos.json. Измените статус, откройте задачу и вернитесь к списку. Слои проекта разделены на data, domain и presentation. |

## Как читать код

Начните с [WaterTracker.kt](module2/water/src/main/java/mephi/practice/water/WaterTracker.kt). В одном файле виден весь путь от нажатия кнопки до обновления текста.

1. Найдите `waterMl` и `streakDays`. Это объём воды и число успешных дней подряд. `rememberSaveable` сохраняет их при повороте экрана.
2. Найдите `onClick` у кнопки «+250 мл». Она меняет `waterMl`. Compose замечает изменение состояния и обновляет текст, который читает это значение.
3. Прочитайте `finishDay()`. Сначала функция сравнивает объём с целью, затем меняет серию и только потом сбрасывает воду.
4. Проверьте расчёт. В начале задано 100 мл. После шести нажатий получится 1600 мл. Завершите день — на экране останется 0 мл и 1 успешный день. На следующий день шесть нажатий дадут ровно 1500 мл. Серия вырастет до двух благодаря условию `>=`.

### Где искать остальные примеры

- **Основы Compose.** В [MainActivity.kt](module2/basics/src/main/java/mephi/practice/module2/MainActivity.kt) найдите `when (exercise)`. Номер определяет, какую функцию из [Exercises.kt](module2/basics/src/main/java/mephi/practice/module2/Exercises.kt) вызвать. Значение `null` возвращает меню. Для приветствия `null` имеет другой смысл — имя не задано.
- **Контакты.** В [Layouts.kt](module2/water/src/main/java/mephi/practice/water/Layouts.kt) сравните `ContactList` и `ContactRow`. Обе функции используют `ContactColumn`. В первом случае блок повторяется для каждого контакта, во втором рядом с ним появляется изображение.
- **Корзина.** В [ShoppingCart.kt](module2/cart/src/main/java/mephi/practice/cart/ShoppingCart.kt) проследите за `products`. Добавление и удаление меняют список. Функция `totalPrice()` каждый раз суммирует актуальные цены. Для бесплатной доставки требуется сумма строго больше 500.
- **LazyColumn.** В [LazyDemoScreen.kt](module3/cards/src/main/java/mephi/practice/lessons/LazyDemoScreen.kt) функция `createLessonCards()` готовит 1000 записей. Вызов `items` связывает каждую запись с `LessonCardView`. Карточки создаются по мере необходимости. Подпись над списком учитывает и частично видимые элементы.
- **Счётчик.** В [CounterApp.kt](module3/counter/src/main/java/mephi/practice/counter/CounterApp.kt) найдите `model::increment`. Это функция, которую кнопка вызовет при нажатии. Откройте [CounterViewModel.kt](module3/counter/src/main/java/mephi/practice/counter/CounterViewModel.kt) и посмотрите, как меняется `count`. При повороте экрана новая Activity получает прежнюю ViewModel. После завершения процесса значение может сброситься.

### Как работает флажок в TodoList

1. [TodoCard.kt](module3/tasks/src/main/java/mephi/practice/todolist/presentation/ui/component/TodoCard.kt) принимает нажатие на флажок. [TodoListScreen.kt](module3/tasks/src/main/java/mephi/practice/todolist/presentation/ui/screen/TodoListScreen.kt) передаёт идентификатор выбранной задачи.
2. [TodoNavigation.kt](module3/tasks/src/main/java/mephi/practice/todolist/navigation/TodoNavigation.kt) связывает обработчик с `model::toggle`. В [TodoViewModel.kt](module3/tasks/src/main/java/mephi/practice/todolist/presentation/viewmodel/TodoViewModel.kt) метод `toggle` запускает изменение статуса через `ToggleTodoUseCase`.
3. [TodoRepositoryImpl.kt](module3/tasks/src/main/java/mephi/practice/todolist/data/repository/TodoRepositoryImpl.kt) находит задачу по ID и создаёт её копию с противоположным статусом. Остальные задачи остаются прежними.
4. ViewModel получает обновлённый список через `GetTodosUseCase` и публикует его в `state`. Экран наблюдает за состоянием и показывает новый статус.

Начальные задачи лежат в [todos.json](module3/tasks/src/main/assets/todos.json). Изменения хранятся в памяти. После полного перезапуска приложение снова читает исходный файл.

## Запуск

Откройте корень репозитория в Android Studio, дождитесь синхронизации Gradle и выберите конфигурацию из группы «Модуль 2» или «Модуль 3» рядом с кнопкой ▶. Общие конфигурации лежат в `.run`. Для каждой выбран запуск главной Activity. Для сборки нужны Android SDK 36 и JDK 17 или 21. Минимальный API устройства — 24.

```sh
./gradlew assembleDebug
./gradlew :module3:tasks:testDebugUnitTest
./gradlew connectedDebugAndroidTest
```

Для последней команды подключите устройство или запустите эмулятор. В Windows используйте `.\gradlew.bat`. APK находятся в каталоге `build/outputs/apk/debug` каждого модуля.

Чтобы проверить обе версии приветствия, соберите и запустите первый модуль по очереди с параметром и без него.

```sh
./gradlew :module2:basics:installDebug -PhelloNull=true
./gradlew :module2:basics:installDebug
```

[Исходная заготовка проекта](https://github.com/pavlentytest/todolist_mvvm_start)
