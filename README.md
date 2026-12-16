# Практические работы по Android

В корне один Gradle-проект с двумя приложениями. Модуль `module2` содержит задания 1–10, `todolist` содержит задания 1–8 модуля 3. Gradle Wrapper и начальная конфигурация взяты из [заготовки](https://github.com/pavlentytest/todolist_mvvm_start).

## Сборка

Открой этот каталог в Android Studio с Android SDK 36 и JDK 17. Выбери конфигурацию `module2` или `todolist` и устройство с Android API 24 или выше.

```powershell
.\gradlew.bat :module2:assembleDebug :todolist:assembleDebug :todolist:testDebugUnitTest
.\gradlew.bat :module2:connectedDebugAndroidTest :todolist:connectedDebugAndroidTest
```

## Демонстрация

- Модуль 2. Задания 2 и 3 можно показать в Preview. В задании 1 дважды запусти сборку, обычно и с параметром Gradle -PhelloNull=true. На экране трекера заверши день после достижения 1500 мл и отдельно заверши день ниже нормы.
- Модуль 3. Переключи статус задачи, открой детали и вернись назад. Открой счётчик, нажми +1 и поверни экран. В Logcat используй фильтр `tag:TodoLifecycle`. Для двух колонок увеличь ширину окна эмулятора.


