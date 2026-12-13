# AdGuard для Android и Android TV 4.16.2

Неофициальная частичная реконструкция двух APK для Android Studio. Gradle компилирует 133 уникальных Java-файла, из них 74 общих. Большая часть приложения, включая базовые классы экранов и сторонние зависимости, пока остаётся в DEX. Нативное ядро поставляется в виде библиотек `.so`. Оригинальный проект на Kotlin и C++ целиком не восстановлен.

| Модуль | Java-файлы с учётом общих | Типы из Java, включая вложенные | Типы в готовых DEX |
| --- | ---: | ---: | ---: |
| [mobile](mobile/src/main/java/com/adguard) | 104 | [249](mobile/prebuilt/migrated.txt) | [28 499](mobile/prebuilt/runtime.tsv) |
| [tv](tv/src/main/java/com/adguard) | 103 | [246](tv/prebuilt/migrated.txt) | [19 866](tv/prebuilt/runtime.tsv) |

## Где менять код

- В [SplashActivity для телефона](mobile/src/main/java/com/adguard/android/ui/activity/SplashActivity.java) есть проверка запуска с рабочего стола и переход к обновлениям. У [ТВ](tv/src/main/java/com/adguard/android/ui/activity/SplashActivity.java) своя реализация.
- В [общей части](shared/src/main/java/com/adguard) находятся Java-обёртки CoreLibs, обработчики событий прокси, модели DNS и фильтров.
- [DnsProxy](mobile/src/main/java/com/adguard/dnslibs/proxy/DnsProxy.java), [группы фильтров](mobile/src/main/java/com/adguard/android/model/filter/FilterGroup.java) и [настройки](mobile/src/main/java/com/adguard/android/storage) содержат ссылки на классы конкретной сборки. В модуле TV для них есть отдельные файлы.
- В каждом модуле лежат манифест, ресурсы и таблица `src/main/stable-ids.txt`. Готовый код обращается к ресурсам по числовым ID, поэтому при редактировании важно их сохранять.

В `prebuilt/runtime.tsv` можно найти класс по имени исходного файла, если оно сохранилось в APK. Предыдущую реконструкцию со Smali и справочной декомпиляцией можно открыть в [истории проекта](https://github.com/nulldevv/adguard-android-studio/tree/42edbea652b3cc194b39837cd35c2f4baca11312).

## Сборка

Откройте корень проекта в Android Studio. Для сборки нужны JDK 21, Android SDK Platform 36 и Build Tools 36.0.0. Укажите путь к SDK через `ANDROID_HOME` или `local.properties`. При первом запуске Gradle загружает зависимости. Оригинальные APK, Apktool и JADX для сборки не нужны.

В Windows с установленной Android Studio можно запустить из PowerShell

```powershell
.\assemble.ps1
```

С заполненным кешем доступен параметр `-Offline`. Для прямого запуска Gradle используйте `.\gradlew.bat :mobile:assembleDebug :tv:assembleDebug` в Windows или `./gradlew :mobile:assembleDebug :tv:assembleDebug` в Linux и macOS.

| Вариант | Результат |
| --- | --- |
| Телефон | `mobile/build/outputs/apk/debug/mobile-debug.apk` |
| Android TV | `tv/build/outputs/apk/debug/tv-debug.apk` |

Обе сборки используют пакет `com.adguard.android` и локальную отладочную подпись. Для проверки подойдут отдельные эмуляторы с Android 9 или новее. Обновить официальную установку этим APK нельзя.

## Проверки

Запустите после сборки из корня проекта с JDK 21 и Python 3.10+.

```powershell
.\gradlew.bat :mobile:checkSource :tv:checkSource
python tools/check_apk.py
```

[SourceChecks.java](tools/SourceChecks.java) выполняет по 24 проверки на JVM, в том числе для настроек DNS, фильтров и статусов запросов. [check_apk.py](tools/check_apk.py) сверяет наборы классов в APK, выявляет дубли и проверяет прямые ссылки из готовых DEX на перенесённые методы и поля. Эти проверки не покрывают вызовы через рефлексию и JNI. Запуск на устройстве пока не проверен.

## Как перенести ещё один класс в Java

1. Добавьте реализацию в `src/main/java` нужного модуля или в `shared/src/main/java`. Сохраните имена и сигнатуры, которые использует байткод, включая вложенные типы.
2. Внесите новые зависимости от готовых классов в `headers.txt` модуля. [Prepare.java](tools/Prepare.java) генерирует из них `prebuilt/headers.jar`. Он подключён через `compileOnly` и не включается в APK.
3. Пересоздайте разделы DEX из соответствующих оригинальных APK 4.16.2. Для этого шага нужен JAR из дистрибутива JADX 1.5.7. Пути в примере замените на локальные.

```powershell
$jadx = 'C:\jadx\lib\jadx-1.5.7-all.jar'
java -cp $jadx tools\Prepare.java 'C:\apk\adguard-4.16.2.apk' mobile
java -cp $jadx tools\Prepare.java 'C:\apk\adguard-tv-4.16.2.apk' tv
```

4. Повторите сборку и проверки. В [runtime.gradle](runtime.gradle) настроена упаковка DEX для Android Gradle Plugin 9.5.2. При обновлении плагина перепроверьте состав APK.
