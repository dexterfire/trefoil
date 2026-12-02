<div align="center">

<sub>[**🇷🇺 Русский**](README.md) · [🇬🇧 English](README.en.md)</sub>

# ☘️ Trefoil Plus

### T3 Code — в кармане.

Нативный Android-клиент для [T3 Code](https://github.com/pingdotgg/t3code). Следите за агентами, отвечайте на подтверждения и двигайте треды с телефона — ноутбук не нужен.

[![Последний релиз](https://img.shields.io/github/v/release/dexterfire/trefoil-plus?label=release&color=2e7d32)](https://github.com/dexterfire/trefoil-plus/releases/latest)
![Android 10+](https://img.shields.io/badge/Android-10%2B-3ddc84?logo=android&logoColor=white)
![Kotlin · Jetpack Compose](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7f52ff?logo=kotlin&logoColor=white)
[![Лицензия: Apache-2.0](https://img.shields.io/badge/license-Apache--2.0-blue)](LICENSE)
[![Форк Trefoil](https://img.shields.io/badge/fork-tajchert%2Ftrefoil-8957e5)](https://github.com/tajchert/trefoil)

**[⬇️ Скачать APK](https://github.com/dexterfire/trefoil-plus/releases/latest)** · [Релизы](https://github.com/dexterfire/trefoil-plus/releases) · [Русская сборка «Plus»](#plus) · [Статус реализации](docs/IMPLEMENTATION_STATUS.md)

<br>

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/threads.png" width="260" alt="Список тредов Grok, Antigravity, Claude, Codex, Cursor и OpenCode, сгруппированный в «Требует вас», «Работает» и «Недавние»"></td>
    <td align="center"><img src="docs/screenshots/orchestration.png" width="260" alt="Claude Fable запускает субагентов Codex, Grok, Antigravity и Claude в одном ходе"></td>
    <td align="center"><img src="docs/screenshots/agents.png" width="260" alt="Лист агентов: провайдер, модель и уровень рассуждений каждого субагента"></td>
  </tr>
  <tr>
    <td align="center"><sub><b>Все провайдеры в одном списке</b></sub></td>
    <td align="center"><sub><b>Fable оркестрирует субагентами</b></sub></td>
    <td align="center"><sub><b>Агенты любых провайдеров</b></sub></td>
  </tr>
</table>

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/approval.png" width="260" alt="Карточка подтверждения команды Grok с кнопками «Разрешить» и «Отклонить»"></td>
    <td align="center"><img src="docs/screenshots/usage.png" width="260" alt="Лимиты Claude, Codex, Cursor и Antigravity"></td>
  </tr>
  <tr>
    <td align="center"><sub><b>Подтверждения</b></sub></td>
    <td align="center"><sub><b>Лимиты, включая Antigravity</b></sub></td>
  </tr>
</table>

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/tablet.png" width="780" alt="Планшет: рейл навигации, список тредов и разговор, ждущий подтверждения команды, рядом"></td>
  </tr>
  <tr>
    <td align="center"><sub><b>Планшеты: рейл, треды и разговор одновременно</b></sub></td>
  </tr>
</table>

<table>
  <tr>
    <td align="center"><img src="docs/screenshots/foldable.png" width="410" alt="Разложенный складной телефон: список тредов рядом с тредами, которые ждут вас"></td>
  </tr>
  <tr>
    <td align="center"><sub><b>Складные: две панели в разложенном виде</b></sub></td>
  </tr>
</table>

</div>

## 💡 Что это простыми словами

T3 Code — это приложение для компьютера, в котором работают AI-агенты: Claude, Codex, Grok, Cursor, OpenCode, Antigravity. Они пишут код, запускают команды и время от времени просят разрешение — «можно выполнить эту команду?».

**Trefoil Plus** — пульт к этому компьютеру в вашем Android-телефоне. Вы видите все треды, читаете ответы агентов, отвечаете на подтверждения и отправляете новые задачи. Агент продолжает работать на вашей машине, даже когда приложение закрыто.

Ни аккаунтов, ни облака посередине: телефон говорит с вашим T3-сервером напрямую — по SSH, по прямой ссылке привязки или через T3 Connect.

## ✨ Возможности

- 🔐 **Подключение как удобно.** SSH с паролем или ключом, прямая привязка по HTTPS, маршруты T3 Connect. Публичный адрес или Tailscale для SSH не нужны.
- 🧵 **Все треды на виду.** Полки «Требует вас», закреплённые, работающие, отложенные, завершённые и архивные — с иконками провайдеров и живыми таймерами.
- 💬 **Полные разговоры.** Сворачиваемые группы шагов, активность команд, файлов и поиска, Markdown, копирование и картинки прямо в ленте.
- ⚡ **Управление на ходу.** Отправить, перехватить (steer) или поставить в очередь, остановить ход, ответить на подтверждения и вопросы агента.
- 🖥️ **Удалённые экраны.** Смотреть и управлять вкладками браузера и подключёнными устройствами, в том числе в полный экран.
- 🌐 **Dev-серверы.** Открыть сервер с хоста во встроенном браузере или пробросить порт на `localhost` телефона.
- 📊 **Лимиты и расход.** Лимиты провайдеров, стоимость и токены — плюс виджет на домашнем экране.
- 🌗 **Сделано для Android.** Телефоны, планшеты и складные, горячие клавиши, светлая и тёмная темы, шифрованные черновики и учётные данные.

> [!NOTE]
> **Ранний релиз.** Загрузка вложений, полный Markdown, диффы, терминалы, удалённые пуш-уведомления, вход в релей T3 Connect и iOS пока в планах. См. [текущие ограничения](docs/IMPLEMENTATION_STATUS.md).

<a id="plus"></a>

## 🧬 Чем «Plus» отличается от Trefoil

Trefoil Plus — это форк [Trefoil](https://github.com/tajchert/trefoil), заточенный под русскоязычного пользователя и собственные сборки:

| Что | Как |
|---|---|
| 🇷🇺 **Русский по умолчанию** | Каждая строка интерфейса — в ресурсах: `values/` по-русски, `values-en/` — английский дубль. Язык на уровне приложения на Android 13+, [подробности](docs/LOCALIZATION.md). |
| 📦 **Отдельное приложение** | Свой `applicationId` (`com.tajchert.trefoil.plus`) и имя «Trefoil Plus»: ставится рядом с оригинальным Trefoil и никогда его не обновляет. Свои данные, виджеты и ярлыки. |
| 🗂️ **Проекты как папки** | Треды группируются по проектам, у каждого проекта свой цвет и иконка — список читается глазами, а не поиском. |
| ⌨️ **Поиск скиллов в композере** | Подсказки по всем именам скиллов, управление стрелками и Enter — без мыши и тапа по списку. |
| 🤖 **APK на каждый пуш** | CI собирает подписанный APK и обновляет [rolling-релиз «Latest build»](https://github.com/dexterfire/trefoil-plus/releases/tag/latest-build) — свежая сборка всегда в один тап. |
| ✅ **Защита от регрессий** | Guard-тест на строковые литералы в UI, скриншот-эталоны Compose, стабилизированные тесты соединения. |

## 🧾 Откуда проект и что внутри

Trefoil Plus не пишется с нуля: это честный форк, и весь код вырос из открытых проектов. Ниже — кто, что и зачем.

| Источник | Лицензия | Что взято и для чего |
|---|---|---|
| **[tajchert/trefoil](https://github.com/tajchert/trefoil)** — база форка | Apache-2.0 | Готовый Android-клиент T3 Code: `core/model`, `core/protocol`, `core/ssh`, `core/session`, Compose-UI, SSH-сессия, экраны и виджеты. Отсюда — весь каркас приложения. |
| **[pingdotgg/t3code](https://github.com/pingdotgg/t3code)** — T3 Code | MIT | Контракт протокола оркестрации (V2, зафиксирован в [`protocol/`](protocol/SPEC.md)), семантика тредов, ходов и подтверждений, референс мобильной подачи, иконки провайдеров и просмотрщики пиксельных стримов. |
| **[tajchert/flocket](https://github.com/tajchert/flocket)** — Flocket | Apache-2.0 | Android-инфраструктура сборки, паттерны дизайна, безопасности и SSH, тестовые фикстуры. |
| **[Effect](https://effect.website) 4.1.2** | MIT | Runtime и Schema внутри встроенных просмотрщиков удалённого экрана. |
| **Inter, JetBrains Mono** | SIL OFL 1.1 | Шрифты интерфейса и кода. |

Полные уведомления об авторстве — в [`NOTICE`](NOTICE) и [`licenses/`](licenses), включая [`T3-Code-MIT.txt`](licenses/T3-Code-MIT.txt).

## 🚀 Начало работы

1. Поставьте [подписанный APK](https://github.com/dexterfire/trefoil-plus/releases/latest) на Android **10 или новее**.
2. Убедитесь, что T3 Code установлен и запущен на вашем компьютере. Trefoil **никогда** не устанавливает, не обновляет и не перезапускает его.
3. Откройте Trefoil Plus и подключитесь одним из способов ниже.

<details>
<summary><b>🔑 По SSH</b></summary>

<br>

Выберите **Подключиться по SSH**, введите хост или IP, имя пользователя SSH и пароль либо приватный ключ, затем сверьте отпечаток сервера. Trefoil найдёт запущенный T3-сервер, заберёт его credential для привязки и спрячет весь HTTP- и WebSocket-трафик внутрь SSH.

- Сохранять логин необязательно; без него при переподключении данные спросят снова.
- В расширенных настройках можно указать свой каталог данных и исполняемый файл T3.
- Изменённый host key SSH блокирует аутентификацию.

</details>

<details>
<summary><b>🔗 Прямая привязка</b></summary>

<br>

1. Создайте ссылку прямой привязки в вашем окружении T3.
2. В Trefoil Plus выберите **Привязать окружение**, вставьте ссылку и дайте окружению имя.

HTTPS-адрес должен быть доступен с телефона и иметь доверенный сертификат. HTTP допускается только для литеральных приватных IPv4-адресов LAN — после включения **Разрешить незашифрованный HTTP в этой приватной сети** для конкретного окружения. Публичный HTTP в интернете заблокирован всегда. Trefoil говорит на протоколе оркестрации T3 **V2**, зафиксированном в [контракте](protocol/SPEC.md).

</details>

<details>
<summary><b>🛰️ T3 Connect</b></summary>

<br>

Включите **T3 Connect** в T3 Code в разделе **Настройки → Общий доступ и доступ**, привяжите Trefoil Plus один раз с любого адреса. Дальше Trefoil узнает адреса LAN, Tailscale и туннеля, попробует их по порядку и вернётся на более быстрый маршрут, как только тот ответит. Вход в релей, удалённые пуш-уведомления и QR-сканирование пока не поддерживаются. См. [маршруты T3 Connect](docs/T3_CONNECT_TUNNEL.md).

</details>

<details>
<summary><b>⚙️ Дополнительные возможности</b></summary>

<br>

- **Фоновая работа.** Тумблер «Держать соединение в фоне» (по умолчанию выключен) держит живое соединение и автопереподключение, пока вы в других приложениях, вместо отключения через 60 секунд. Работает через foreground-service с уведомлением и кнопкой «Отключить». Отдельная настройка **Уведомлять об активности агента** (включена) присылает локальные уведомления: нужно подтверждение, ждёт ввода, агент завершил или упал.
- **Файлы.** Ссылки на файлы и вложения скачиваются в **Downloads/Trefoil**, открываются и делятся. Карточки APK открывают установщик Android.
- **Удалённые экраны.** **Сессии экрана** в тулбаре треда открывают вкладки браузера и подключённые устройства; **На весь экран** прячет системный интерфейс. Есть явный захват и освобождение управления, back/forward/reload, текст и поворот. Медиа остаётся на проверенном соединении, включая SSH; жесты не повторяются после переподключения.
- **Dev-серверы.** **Dev servers** в меню или чип **Dev server** в шапке треда показывают серверы на хосте: порт, процесс и агент, который их запустил. **Open** пробрасывает порт во встроенный браузер, **Open in browser** — в `http://localhost:<port>/`. Пробросы не переживают разрыв и не запускаются сами.

</details>

## 🛠️ Сборка из исходников

Нужны Java **21** и Android SDK platform **37.0**. Задайте `ANDROID_HOME` или `sdk.dir` в игнорируемом `android/local.properties`.

```sh
cd android
./gradlew :core:model:test :core:ssh:test :core:protocol:test :core:session:test :app:testDebugUnitTest :app:lintDebug :app:assembleDebug
```

Debug-APK появится в `android/app/build/outputs/apk/debug/app-debug.apk`.

Для подписанного релиза настройте игнорируемый `android/keystore.properties` и выполните:

```sh
cd android
./gradlew :app:testDebugUnitTest :app:lintRelease :app:assembleRelease
```

Скриншот-тесты: `./gradlew :app:testDebugScreenshotTestDefaultTestSuite` проверяет, `:app:updateDebugScreenshotTestDefaultTestSuite` перезаписывает эталоны — см. [docs/SCREENSHOT_TESTING.md](docs/SCREENSHOT_TESTING.md).

## 🛡️ Безопасность и приватность

- Токены шифруются через Android Keystore и исключены из бэкапов.
- «Забыть окружение» удаляет локальные учётные данные; доступ на сервере отзывается в T3.
- Работа агентов продолжается, когда Trefoil закрыт.
- Неизвестный результат записи никогда не повторяется автоматически: сначала проверьте разговор.
- Host key SSH проверяется до аутентификации; изменённый ключ — отказ.

## 🗂️ Структура проекта

| Путь | Назначение |
|---|---|
| `android/core/model` | Контракт нативного клиента и неизменяемое состояние |
| `android/core/protocol` | Обработка wire-протокола Effect RPC |
| `android/core/ssh` | Проверенный SSH-вход, обнаружение, команды и loopback-проброс |
| `android/core/session` | Авторизация, подписки и команды |
| `android/app` | Compose-UI, жизненный цикл, шифрованные учётные данные, виджеты, локализация |
| `protocol` | Платформенно-независимый контракт и фикстуры для будущего iOS |
| `docs` | Статус реализации, локализация, релизы, скриншот-тесты, заметки и планы |

Application ID: `com.tajchert.trefoil.plus`.

📚 [Релизы и подпись](docs/RELEASING.md) · [Локализация](docs/LOCALIZATION.md) · [Скриншот-тесты](docs/SCREENSHOT_TESTING.md) · [Проверка совместимости с живым T3](docs/reference/live-wire-validation.md)

## 📄 Лицензия

[Apache-2.0](LICENSE) · [Уведомления об авторстве](NOTICE) · [Атрибуция T3 Code (MIT)](licenses/T3-Code-MIT.txt)

<sub>Trefoil Plus — независимый клиент для T3 Code и форк Trefoil. T3 Code — проект T3 Tools Inc.</sub>

<div align="center">

<br>

### 🔗 Публичный репозиторий

**[Trefoil Plus → github.com/dexterfire/trefoil-plus](https://github.com/dexterfire/trefoil-plus)**

<sub>[🇬🇧 Read this in English](README.en.md)</sub>

</div>
