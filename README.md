# NetCheck — Проверка подключения к Интернету

Android-приложение на **Java**: проверка наличия интернет-соединения по нажатию кнопки. Фон экрана меняется в зависимости от статуса подключения.

**Практическое занятие №14**, Тема 5 — Мобильная разработка.

---

## Стек

| Компонент | Версия |
|-----------|--------|
| Язык | Java |
| UI | XML layouts (ConstraintLayout) |
| Сеть | ConnectivityManager, NetworkInfo |
| AGP | 8.7.3 |
| Gradle | 8.9 |
| compileSdk | 34 |
| minSdk | 24 |

---

## Как работает

1. На экране — кнопка-изображение (ImageButton) в центре
2. При нажатии приложение проверяет подключение к сети
3. Если интернет **есть** — фон становится зелёным (online), Toast: "Подключение установлено"
4. Если интернета **нет** — фон становится красным (offline), Toast: "Подключение отсутствует"

---

## Структура проекта

```
app/src/main/
├── java/com/example/netcheck/
│   └── MainActivity.java        ← логика проверки сети
├── res/
│   ├── drawable/
│   │   ├── check.xml            ← иконка кнопки (Wi-Fi)
│   │   ├── online.xml           ← зелёный фон (есть сеть)
│   │   └── offline.xml          ← красный фон (нет сети)
│   ├── layout/
│   │   └── activity_main.xml    ← ImageButton в центре экрана
│   └── values/
│       ├── strings.xml
│       ├── colors.xml
│       └── themes.xml
└── AndroidManifest.xml          ← разрешения INTERNET, ACCESS_NETWORK_STATE, ACCESS_WIFI_STATE
```

---

## Разрешения

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
<uses-permission android:name="android.permission.ACCESS_WIFI_STATE" />
```

---

## Как собрать

1. Открой проект в Android Studio
2. **File → Sync Project with Gradle Files**
3. Запусти через **Run** (`Shift + F10`)
4. Проверь при включённом и выключенном интернете (Wi-Fi или мобильные данные)
