# Сборка в Termux + Ubuntu proot (ARM64)

Путь рассчитан на Ubuntu 26.04 ARM64 в Termux. Системный Gradle 4.4.1 не используйте для самой сборки приложения; он нужен только для первоначальной генерации Gradle Wrapper.

## 1. Проверка Java
```bash
java -version
echo "$JAVA_HOME"
```
Для AGP 8.13 используйте JDK 17. Если активен другой JDK:
```bash
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk-arm64
export PATH="$JAVA_HOME/bin:$PATH"
```

## 2. Android SDK
Установите Android command-line tools и платформу Android SDK 36, Build Tools 36.0.0, Platform Tools. Укажите путь, например:
```bash
export ANDROID_HOME="$HOME/Android/Sdk"
export ANDROID_SDK_ROOT="$ANDROID_HOME"
export PATH="$PATH:$ANDROID_HOME/cmdline-tools/latest/bin:$ANDROID_HOME/platform-tools"
```
Затем примите лицензии и установите компоненты:
```bash
yes | sdkmanager --licenses
sdkmanager "platform-tools" "platforms;android-36" "build-tools;36.0.0"
```
Если `sdkmanager` отсутствует, сначала установите Android command-line tools из официального архива Google.

## 3. Распаковка и Wrapper
```bash
unzip BossDashboard-MVP.zip
cd BossDashboard
# Системный Gradle 4.4.1 слишком старый. Скачиваем временный Gradle 8.13:
cd /tmp
curl -L --fail -o gradle-8.13-bin.zip https://services.gradle.org/distributions/gradle-8.13-bin.zip
unzip -q gradle-8.13-bin.zip
cd -   # вернуться в каталог BossDashboard
/tmp/gradle-8.13/bin/gradle wrapper --gradle-version 8.13 --distribution-type bin
chmod +x gradlew
```
После этого сборку всегда запускайте через `./gradlew`, а не системный `gradle`.

## 4. Проверка и сборка APK
```bash
./gradlew --version
./gradlew :app:assembleDebug
```
APK:
```text
app/build/outputs/apk/debug/app-debug.apk
```

## 5. Установка на подключённый Android
```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## 6. Сборка AAB для Google Play (позже)
```bash
./gradlew :app:bundleRelease
```
Перед публикацией потребуется release signing config, проверка targetSdk 36 и актуальным требованиям Google Play, privacy policy и заполнение Play Console.

## Диагностика
```bash
./gradlew --stop
./gradlew :app:assembleDebug --stacktrace
```
Если сборка падает, отправьте полный вывод от первой строки `FAILURE: Build failed` до конца.
