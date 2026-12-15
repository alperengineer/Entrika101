# Entrika 101 — Başlangıç paketi

**Kesin uygulama adı:** Entrika 101  
**Gradle proje adı:** `Entrika101`  
**Android namespace / applicationId:** `com.entrika101`  
**Minimum SDK:** 26 (Android 8.0)  
**Mimari:** Kotlin + Jetpack Compose + Material 3 + MVVM, tek app modülü, çevrimdışı.

Bu paket mevcut soru bankasını ve Codex talimatlarını içerir. Derlenebilir Android projesi, APK veya gerçek GIF/ses dosyaları değildir. `PROJECT_TREE.md` geliştirilecek nihai yapıyı gösterir.

## Android Studio ve Codex

1. Android Studio → New Project → Empty Activity (Compose).
2. Name: `Entrika101`, Package name: `com.entrika101`, Minimum SDK: API 26, Kotlin DSL. Proje oluşturulduktan sonra `app_name` değerini `Entrika 101` yap.
3. ZIP içindeki `AGENTS.md`, `README.md`, `PROJECT_TREE.md` ve `app/src/main/assets/` dizinini Android Studio projesinin köküne aynı göreli yollarla kopyala. Gradle dosyalarını veya mevcut Android kaynaklarını silme.
4. Codex'e aşağıdaki talimatı ver. Önce eksiksiz oyun akışı, ardından medya ve cihaz testi.
5. Kullanım hakkın olan GIF/MP3 dosyalarını `media_catalog.json` içindeki yerel yollarla assets/gifs ve assets/audio altına ekle. Kaynak sayfaları gerçek medya URL'si değildir. Dosya bulunmazsa estetik fallback zorunlu. Q2'nin repliğini gerçek sesle karşılaştır.
6. `./gradlew testDebugUnitTest assembleDebug` (Windows: `gradlew.bat testDebugUnitTest assembleDebug`) çalıştır. APK varsayılan olarak `app/build/outputs/apk/debug/app-debug.apk` altında oluşur. Telefonda uçak modunda baştan sona test et.

## Codex başlangıç talimatı

AGENTS.md, PROJECT_TREE.md ve app/src/main/assets/data altındaki dört JSON dosyasını oku. Entrika 101 uygulamasını mevcut Android Studio projesinde Kotlin, Compose ve MVVM ile uçtan uca geliştir. Proje kimliği com.entrika101 ve ekranda Entrika 101 olarak kesinlikle korunmalıdır. Tüm 10 soruyu, 40 tepkiyi, 11 olay türünü ve fiziksel hediye finalini gerçekleştir. Medya eksikse fallback kullan; geliştirmeyi durdurma. Derleme ve testleri çalıştır, APK yolunu ve gerçekten kalan eksikleri bildir.
