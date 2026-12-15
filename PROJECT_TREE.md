# Entrika 101 — Nihai proje ağacı

Bu ağaç geliştirme hedefidir. Başlangıç ZIP dosyasında yalnızca üç Markdown dosyası, dört JSON dosyası ve boş medya dizinleri bulunur. Android Studio şablonu Gradle/manifest/kaynak iskeletini oluşturur; Codex Kotlin dosyalarını geliştirir. GIF ve ses adları katalogda tanımlıdır; gerçek medya dosyaları henüz yoktur. `local.properties`, `.gradle/`, `build/` ve makineye özel dosyalar gösterilmemiştir. `libs.versions.toml` şablon kullanıyorsa korunur.

```text
Entrika101/
├── AGENTS.md
├── README.md
├── PROJECT_TREE.md
├── .gitignore
├── settings.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
└── app/
    ├── build.gradle.kts
    ├── proguard-rules.pro
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── java/com/entrika101/
        │   │   ├── MainActivity.kt
        │   │   ├── data/
        │   │   │   ├── model/
        │   │   │   │   ├── Question.kt
        │   │   │   │   ├── AnswerOption.kt
        │   │   │   │   ├── Reaction.kt
        │   │   │   │   ├── MediaAsset.kt
        │   │   │   │   ├── EventContent.kt
        │   │   │   │   └── GameConfig.kt
        │   │   │   ├── local/AssetDataSource.kt
        │   │   │   └── repository/QuestionRepository.kt
        │   │   ├── domain/
        │   │   │   ├── model/
        │   │   │   │   ├── GameSession.kt
        │   │   │   │   ├── AnswerResult.kt
        │   │   │   │   ├── GameScore.kt
        │   │   │   │   └── TrollEventType.kt
        │   │   │   └── engine/
        │   │   │       ├── GameEngine.kt
        │   │   │       ├── ReactionEngine.kt
        │   │   │       ├── TrollEngine.kt
        │   │   │       ├── EventScheduler.kt
        │   │   │       ├── ScoreEngine.kt
        │   │   │       └── RewardEngine.kt
        │   │   ├── presentation/
        │   │   │   ├── Entrika101App.kt
        │   │   │   ├── state/
        │   │   │   │   ├── GameUiState.kt
        │   │   │   │   ├── GamePhase.kt
        │   │   │   │   └── GameAction.kt
        │   │   │   ├── viewmodel/GameViewModel.kt
        │   │   │   ├── screens/
        │   │   │   │   ├── WelcomeScreen.kt
        │   │   │   │   ├── QuestionScreen.kt
        │   │   │   │   ├── ReactionScreen.kt
        │   │   │   │   ├── SpecialEventScreen.kt
        │   │   │   │   ├── FinaleScreen.kt
        │   │   │   │   ├── RewardScreen.kt
        │   │   │   │   └── CreditsScreen.kt
        │   │   │   ├── components/
        │   │   │   │   ├── EpisodeHeader.kt
        │   │   │   │   ├── AnswerButton.kt
        │   │   │   │   ├── ReactionMedia.kt
        │   │   │   │   ├── SoundToggle.kt
        │   │   │   │   ├── GiftBox.kt
        │   │   │   │   └── events/
        │   │   │   │       ├── TwitterEvent.kt
        │   │   │   │       ├── VarEvent.kt
        │   │   │   │       ├── BreakingNewsEvent.kt
        │   │   │   │       ├── AdBreakEvent.kt
        │   │   │   │       ├── FamilyCouncilEvent.kt
        │   │   │   │       ├── CallbackEvent.kt
        │   │   │   │       ├── AchievementEvent.kt
        │   │   │   │       ├── BonusEvent.kt
        │   │   │   │       ├── AdminBonusEvent.kt
        │   │   │   │       ├── PersonalCallbackEvent.kt
        │   │   │   │       └── ScriptOverrideEvent.kt
        │   │   │   ├── animation/GameAnimations.kt
        │   │   │   └── theme/
        │   │   │       ├── Color.kt
        │   │   │       ├── Type.kt
        │   │   │       └── Theme.kt
        │   │   └── media/
        │   │       ├── MediaCatalog.kt
        │   │       ├── MediaManager.kt
        │   │       └── AudioManager.kt
        │   ├── assets/
        │   │   ├── data/
        │   │   │   ├── questions.json
        │   │   │   ├── events.json
        │   │   │   ├── media_catalog.json
        │   │   │   └── game_config.json
        │   │   ├── gifs/
        │   │   │   ├── ferhunde_glass.gif
        │   │   │   ├── hayriye_shock.gif
        │   │   │   ├── hayriye_stare.gif
        │   │   │   ├── ali_angry.gif
        │   │   │   ├── fikret_cevriye.gif
        │   │   │   ├── hayriye_gossip.gif
        │   │   │   ├── ali_dance.gif
        │   │   │   ├── ferhunde_sad.gif
        │   │   │   ├── pembe_gorkem.gif
        │   │   │   ├── nursema_queen.gif
        │   │   │   ├── nilay.gif
        │   │   │   └── omer_tired.gif
        │   │   ├── audio/
        │   │   │   ├── ali_replik.mp3
        │   │   │   ├── ferhunde_replik.mp3
        │   │   │   ├── cevriye_replik.mp3
        │   │   │   └── fatih_replik.mp3
        │   │   └── videos/ (isteğe bağlı)
        │   └── res/
        │       ├── drawable/
        │       ├── mipmap-*/
        │       └── values/
        │           ├── strings.xml
        │           └── themes.xml
        ├── test/java/com/entrika101/
        │   ├── GameEngineTest.kt
        │   ├── ReactionEngineTest.kt
        │   ├── EventSchedulerTest.kt
        │   ├── ScoreEngineTest.kt
        │   ├── RewardEngineTest.kt
        │   └── ContentValidationTest.kt
        └── androidTest/java/com/entrika101/
            └── GameFlowTest.kt
```
