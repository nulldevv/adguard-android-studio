# AdGuard 4.16.2 для Android и Android TV

Неофициальная реконструкция двух приложений для Android Studio. Все 48 860 исходных типов двух модулей привязаны к Java-файлам. Для сборки не нужны исходные APK, файлы Smali или готовые DEX. Все тела методов управляемого кода компилирует javac, затем Android SDK D8 создаёт DEX.

В проекте 47 317 Java-файлов приложений, включая 176 общих. Из последних 16 446 классов 4 988 компилируются напрямую из Java. Для остальных 11 458 классов требуется отдельный этап связывания. В них встречаются обфусцированные имена, переменные вида `o0` и `i0`, явные переходы через `switch`. Оригинальные файлы Kotlin, имена многих переменных и исходные структуры управления утрачены. Нативное ядро и другие библиотеки `.so` оставлены в двоичном виде для четырёх архитектур.

| Модуль | Файлы Java с общими | Типы в main и shared | Типы в readable | Типы в ported | Типы в lowered | Всего типов |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| [Телефон](mobile/sources.tsv) | 28 055 | 1 763 | 1 932 | 18 453 | 6 600 | 28 748 |
| [Android TV](tv/sources.tsv) | 19 438 | 1 702 | 1 693 | 11 859 | 4 858 | 20 112 |

В каждом модуле `sources.tsv` связывает имя класса в APK, исходное имя файла из отладочных данных и путь в проекте. Сюда входят сторонние зависимости и вложенные классы. Android Gradle Plugin и D8 при сборке также создают вспомогательные типы.

## Сборка

Откройте корень проекта в Android Studio. Потребуются JDK 21, Android SDK Platform 36 и Build Tools 36.0.0. Укажите путь к SDK через `ANDROID_HOME` или `local.properties`. На Windows скрипт также проверяет стандартные пути Android Studio и SDK. Для первой загрузки зависимостей Gradle нужен интернет.

Для обычной сборки в PowerShell выполните

```powershell
.\assemble.ps1
```

Для чистой сборки с проверками понадобится Python 3.10 или новее. С заполненным кешем Gradle можно добавить параметр `-Offline`.

```powershell
.\assemble.ps1 -Clean -Check
```

В Linux и macOS используйте Gradle Wrapper. На Windows эти же задачи доступны через `.\gradlew.bat`.

```sh
./gradlew clean :mobile:checkSource :tv:checkSource :mobile:assembleDebug :tv:assembleDebug
python3 tools/check_apk.py
```

| Вариант | APK |
| --- | --- |
| Телефон | `mobile/build/outputs/apk/debug/mobile-debug.apk` |
| Android TV | `tv/build/outputs/apk/debug/tv-debug.apk` |

Обе сборки используют имя пакета `com.adguard.android` и локальную отладочную подпись. Установить их одновременно в один профиль нельзя. Для тестов подойдут отдельные эмуляторы с Android 9 или новее. Отладочный ключ не позволяет обновить официальную установку.

## Где менять код

В обоих модулях все 354 исходных типа пакета `com.adguard.flm` собираются из Java. [FlmAdapter](shared/src/main/java/com/adguard/flm/FlmAdapter.java) описывает 33 операции менеджера фильтров. [Реализация](shared/src/main/java/com/adguard/flm/FlmAdapterImpl.java) передаёт сообщения Protobuf в [драйвер JNI](shared/src/main/java/com/adguard/flm/driver/FilterListManagerDriver.java) и обрабатывает результаты. Модели сообщений используют разные классы зависимости Okio в [версии для телефона](mobile/src/main/java/com/adguard/flm/protobuf) и [версии для ТВ](tv/src/main/java/com/adguard/flm/protobuf).

Все 140 типов пакета `com.adguard.corelibs` и 44 типа `com.adguard.dnslibs` в каждом модуле собираются из Java. [ProxyServer](shared/src/main/java/com/adguard/corelibs/proxy/ProxyServer.java) передаёт события слушателям через исполнитель задач. У [CoreWebClient](shared/src/main/java/com/adguard/corelibs/proxy/webview/CoreWebClient.java) часть обработчиков WebView различается в версиях для телефона и ТВ. Реализация нативного ядра остаётся в библиотеках `.so`.

Старые форматы настроек описаны в `timevariance` для [телефона](mobile/src/main/java/com/adguard/android/timevariance/timeline_type) и [ТВ](tv/src/main/java/com/adguard/android/timevariance/timeline_type). В мобильных форматах N85 и N86 есть модели фильтров, метаданных и тегов. Код сериализации JSON, включая разбор упакованных объектов и массивов, находится в [Z3](mobile/src/main/java/Z3) и [c3](tv/src/main/java/c3). Имена классов сохранены для совместимости с вызывающим кодом.

Для SQLite и ZIP общие типы находятся в [shared](shared/src/main/java/com/adguard/mobile/multikit/common/storage). Драйверы и обработчики нативных вызовов вынесены в соответствующие модули [mobile](mobile/src/main/java/com/adguard/mobile/multikit/common/storage) и [tv](tv/src/main/java/com/adguard/mobile/multikit/common/storage).

- Запуск приложения, настройка WorkManager и события жизненного цикла находятся в [AdguardApplication для телефона](mobile/src/main/java/com/adguard/android/AdguardApplication.java) и [для ТВ](tv/src/main/java/com/adguard/android/AdguardApplication.java).
- [Экраны телефона](mobile/src/main/java/com/adguard/android/ui/activity) включают запуск приватного браузера из ярлыка и начальную настройку браузера. В [экранах ТВ](tv/src/main/java/com/adguard/android/ui/activity/tv) можно менять навигацию при знакомстве с приложением, входе и отправке журналов.
- В [общих исходниках](shared/src/main/java/com/adguard) находятся Java-обёртки CoreLibs, модели DNS, настройки и обработчики событий прокси.
- [Группы фильтров](mobile/src/main/java/com/adguard/android/model/filter/FilterGroup.java), [темы и настройки](mobile/src/main/java/com/adguard/android/storage) и [DnsProxy](mobile/src/main/java/com/adguard/dnslibs/proxy/DnsProxy.java) используют зависимости конкретной версии. В модуле ТВ есть отдельные реализации.
- В обоих модулях таблицы `src/main/stable-ids.txt` сохраняют числовые ID ресурсов. Общие классы ресурсов библиотек, например [AppCompat](shared/src/main/java/androidx/appcompat/R.java) и [Material](shared/src/main/java/com/google/android/material/R.java), ссылаются на поля ресурсов своего модуля и сохраняют порядок элементов `styleable`. В [мобильной](mobile/src/main/java/e) и [телевизионной](tv/src/main/java/e) версиях Java-классы связывают старые имена полей с ресурсами `R`.

## Перенесённые классы

В каталогах [mobile/src/ported](mobile/src/ported/java) и [tv/src/ported](tv/src/ported/java) находятся дополнительные исходники Java. Примеры включают [обработчик загрузки телефона](mobile/src/ported/java/com/adguard/android/receiver/BootUpReceiver.java) и [обработчик загрузки ТВ](tv/src/ported/java/com/adguard/android/receiver/BootUpReceiver.java). Также перенесены обработчики событий экранов, модели, части AndroidX, Material и других библиотек.

Чтобы найти тип, откройте файл `sources.tsv` своего модуля и найдите полное имя или исходное имя файла. Вложенные типы могут лежать отдельно с символом `$` в имени. На файловых системах без различия регистра, например в Windows, `I2.A` и `I2.a` требуют разных корней. Поэтому Gradle подключает также `src/ported1/java` и остальные пронумерованные каталоги.

В пакете `com.adguard.android.receiver` все 32 типа для [телефона](mobile/src/ported/java/com/adguard/android/receiver) и 20 типов для [ТВ](tv/src/ported/java/com/adguard/android/receiver) собираются из Java. В мобильной версии здесь же находятся [виджет защиты](mobile/src/ported/java/com/adguard/android/receiver/WidgetProvider.java) и [виджет приватного браузера](mobile/src/ported/java/com/adguard/android/receiver/PrivateBrowserWidgetProvider.java).

В обработчиках запуска для [телефона](mobile/src/ported/java/com/adguard/android/ui/activity/BackgroundLauncherActivity.java) и [ТВ](tv/src/ported/java/com/adguard/android/ui/activity/BackgroundLauncherActivity.java) вручную восстановлены ветви для уведомления и плитки быстрых настроек. События запуска обрабатывают методы `N()` на телефоне и `F()` на ТВ. Код, который отслеживает состояние защиты, находится в [мобильном](mobile/src/ported/java/com/adguard/android/service/protectionstate/b.java) и [телевизионном](tv/src/ported/java/com/adguard/android/service/protectionstate/b.java) модулях.

Большинство этих файлов получено автоматическим переносом. В них сохранены имена из APK, часть локальных переменных имеет условные имена, а некоторые ветви кода повторяются.

## Прямая компиляция Java

В мобильной версии 690 классов перенесены в main и shared, ещё 1 932 в [readable](mobile/src/readable/java). Для ТВ эти числа составляют 673 и [1 693](tv/src/readable/java). В [общих коллекциях](shared/src/main/java/androidx/collection) находятся реализации циклической очереди и кеша. В [мобильном модуле](mobile/src/readable/java/A/c.java) видны имена полей и параметров EventInfoProperties.

Классы readable компилируются совместно с ported для разрешения взаимных ссылок. Их байткод попадает в JAR прямо из javac без обработки ASM. На этапе компиляции main файл compile-api.jsonl предоставляет сигнатуры ещё не собранных типов readable. При изменении публичной сигнатуры в readable обновите и соответствующее объявление. Реализации берутся только из Java.

Таблицы [телефона](mobile/kotlin-names.tsv) и [ТВ](tv/kotlin-names.tsv) сопоставляют сигнатуры JVM с именами из метаданных Kotlin. Сохранившиеся данные неполны. Для части классов lowered выбраны имена по исходному файлу. Они помогают навигации и могут отличаться от оригинальных названий. Имена в APK сохраняются для совместимости с вызывающим кодом.

## Как собираются классы

[ported.gradle](ported.gradle) запускает [CompilePorted.java](tools/CompilePorted.java) для дополнительных корней. Компилятор javac пишет результаты сразу в промежуточный JAR, сохраняя различия регистра. ASM восстанавливает атрибуты классов, аннотации Kotlin и имена методов по `attributes.jsonl` соответствующего модуля. В Java методы с одинаковыми параметрами не могут различаться только возвращаемым типом. Такие методы получают отдельные имена в исходниках, а при сборке возвращаются имена из APK. Файл атрибутов не содержит тел методов. Затем D8 из Android SDK Build Tools 36.0.0 преобразует полученный JAR в DEX в каталоге `build`.

## Низкоуровневый перенос на Java

В [mobile/src/lowered](mobile/src/lowered/java/lowered) и [tv/src/lowered](tv/src/lowered/java/lowered) находятся классы со сложными переходами, циклами, обработчиками исключений или конфликтами сигнатур. Примером служит обработчик жизненного цикла приложения для [телефона](mobile/src/lowered/java/lowered/com/adguard/android/management/ApplicationLifecycleManager.java) и [ТВ](tv/src/lowered/java/lowered/com/adguard/android/management/ApplicationLifecycleManager.java).

В этих файлах метод получает явную ссылку `self` на экземпляр. Для ссылок используется `Object`, для целых значений и битовых представлений чисел с плавающей точкой используются `int` и `long`. Переменная `block` выбирает следующую ветвь. Обработчики исключений выражены через `try` и `catch`. В комментарии перед методом указана его исходная сигнатура.

[Сценарий сборки](runtime.gradle) выполняет следующие этапы.

1. [Views.java](tools/java/Views.java) по таблице `bindings.tsv` создаёт доступные только при компиляции описания типов `api.*` и `caught.*`. Они нужны из-за обфускации, несовместимых имён, доступа к закрытым членам и перегрузок, различающихся только возвращаемым типом. Вспомогательные вызовы `bridge.Runtime` обозначают операции приведения типов, сравнения и синхронизации.
2. [LoweredJava.java](tools/java/LoweredJava.java) передаёт исходники из `sources.tsv` компилятору javac партиями. Результат сохраняется в `build/generated/lowered/Debug/raw.jar`.
3. [AndroidLinker.java](tools/java/AndroidLinker.java) обрабатывает классы javac с помощью ASM. Он заменяет компиляционные имена исходными ссылками, восстанавливает конструкторы и прямые переходы между ветвями, возвращает исходные сигнатуры методов из `functions.tsv`. Связанные классы попадают в `classes.jar`. Для других корней Java этот же инструмент генерирует отдельные заголовки без реализаций.
4. D8 компилирует `classes.jar`. [DexMetadata.java](tools/java/DexMetadata.java) использует библиотеку dexlib2 для записи исходных аннотаций, признаков доступа, параметров и значений полей из `definitions.jsonl`. Тела методов и обработчики исключений берутся из результата D8. Готовые разделы поступают в задачу упаковки APK.

При правке существующего метода сохраняйте типы параметров, соответствие имён и форму переходов. Для перехода между ветвями присвойте `block` номер целевой ветви и выполните `continue`. Добавление или переименование класса, поля и метода требует синхронного изменения таблиц модуля. Изменения можно проверить командой `.\assemble.ps1 -Clean -Check`. Весь проект следует собирать через Gradle, поскольку самостоятельный запуск javac пропустит этап связывания.

## Проверки

- [SourceChecks.java](tools/SourceChecks.java) выполняет 32 проверки логики DNS, фильтров, статусов запросов и разбора упакованных данных JSON в каждом модуле.
- [PortedChecks.java](tools/PortedChecks.java) выполняет 26 проверок граничных значений, операций с цветом и направления текста.
- [VerifyLinked.java](tools/java/VerifyLinked.java) проверяет стек, типы операндов и переходы всех реализаций методов из корней `lowered` до преобразования в DEX.
- [LoweredChecks.java](tools/LoweredChecks.java) выполняет 1 784 проверки классов без подключения результатов связывания на JVM. В тестах используются арифметика, циклический массив, синхронизированный кеш, обработка ошибок разбора чисел и преобразования цветов.
- [check_apk.py](tools/check_apk.py) сверяет пути, результаты компиляции и разделы DEX внутри APK, ищет повторяющиеся классы, отсутствующие прямые ссылки и утечки вспомогательных типов. Он также отклоняет входные файлы Smali, DEX, APK и скомпилированные классы приложений.

Эти проверки не покрывают поведение всех экранов на устройстве, рефлексию, работу VPN и выполнение нативного кода через JNI.
