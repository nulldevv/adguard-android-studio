# AdGuard 4.16.2 для Android и Android TV

Неофициальная реконструкция двух приложений для Android Studio. Оба APK собираются **без готовых DEX**. Gradle компилирует Java через javac и D8, остальные классы собирает из текстовых файлов Smali. Исходные APK для сборки не нужны.

Перенос на Java продолжается. В проекте 562 Java-файла приложения, из них 173 общих. Большая часть кода пока представлена на Smali. Нативное ядро и другие библиотеки `.so` сохранены в двоичном виде для четырёх архитектур. Оригинальные исходники Kotlin и C++ полностью не восстановлены.

| Модуль | Файлы Java, включая общие | Классы из Java с вложенными | Классы из Smali | Всего исходных классов |
| --- | ---: | ---: | ---: | ---: |
| [Телефон](mobile/sources.tsv) | 380 | 1 073 | 27 675 | 28 748 |
| [Android TV](tv/sources.tsv) | 355 | 1 029 | 19 083 | 20 112 |

В каждом модуле файл `sources.tsv` связывает имя класса в APK, исходное имя файла из отладочных данных и путь в проекте. В таблице учтены и сторонние зависимости. При сборке Android Gradle Plugin дополнительно создаёт классы ресурсов.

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

## Как собираются классы

[Сценарий Gradle](runtime.gradle) запускает [Headers.java](tools/Headers.java), который читает объявления Smali из списка `headers.txt` и их базовые типы. Сгенерированный `build/generated/compileOnly/headers.jar` нужен только javac. В APK попадают настоящие реализации, которые [AssembleSmali.java](tools/AssembleSmali.java) собирает с помощью библиотеки из Apktool 3.0.3. При обновлении Android Gradle Plugin проверьте настройку упаковки DEX в `runtime.gradle`.

При переносе очередного класса сохраните нужные имена и сигнатуры, замените соответствующие файлы Smali реализацией на Java и обновите пути в `sources.tsv`, включая вложенные классы. Добавьте в `headers.txt` новые зависимости от Smali и уберите перенесённые типы. Для общего кода обновите оба модуля.

## Границы проверок

[SourceChecks.java](tools/SourceChecks.java) выполняет по 32 проверки логики DNS, фильтров, статусов запросов и разбора упакованных данных JSON на JVM. [check_apk.py](tools/check_apk.py) проверяет отсутствие готовых DEX во входных файлах, состав каждого раздела APK, дубли классов и прямые ссылки из Smali на поля и методы Java. Проверки не покрывают поведение на устройстве, рефлексию и вызовы через JNI.
