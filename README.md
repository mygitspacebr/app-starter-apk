# App Starter — APK pelo GitHub Actions (sem Android Studio)

App Android mínimo em Kotlin, pronto para compilar exclusivamente pelo
GitHub Actions e gerar o APK.

## O que é

- Um app simples que mostra uma tela com um texto.
- Nada de Android Studio: o código e o workflow já estão aqui.
- A compilação acontece no GitHub Actions, no runner do GitHub.

## Como usar (3 passos)

1. Crie um repositório novo no GitHub e envie todos os arquivos deste
   projeto para ele (pode enviar o ZIP, ou subir a pasta).
2. Abra a aba **Actions** do repositório. O workflow `Build APK` vai
   rodar sozinho a cada push. Se não rodar, clique em
   **Build APK > Run workflow**.
3. Quando terminar, baixe o APK em **Actions > Build APK > Artifacts >
   app-debug-apk**. É o arquivo `app-debug.apk`, pronto para instalar
   no celular.

## O que está no projeto

- `app/src/main/java/com/exemplo/appstarter/MainActivity.kt` — a tela
  do app (uma Activity simples, sem Compose e sem dependências extras).
- `app/src/main/AndroidManifest.xml` — manifesto do app.
- `app/build.gradle.kts` e `build.gradle.kts` — configuração do Gradle
  (AGP 8.5.2, Gradle 8.7, Kotlin 2.0.20, compileSdk 34, JDK 17).
- `.github/workflows/build-apk.yml` — o workflow que compila e publica
  o APK como artefato.
- `gradle.properties` e `settings.gradle.kts` — configurações do projeto.

## Se a build falhar

Copie o log da aba Actions e me envie aqui no chat (ou envie o ZIP do
projeto com a alteração que você quer). Eu corrijo o workflow ou o
código e te devolvo atualizado.

## Se o seu projeto for Flutter ou React Native

Este starter é Kotlin nativo. Se o seu projeto real for Flutter ou
React Native, me diga qual é que eu adapto o workflow para ele — a
ideia aqui é só testar o fluxo completo (enviar > compilar no GitHub >
baixar o APK) com um app pequeno antes de usar o seu projeto de verdade.
