# FamilyGrandi (Android TV)

App de Karaokê para TV Box Android (Android TV).

## Recursos iniciais
- Compose for TV, Media3/ExoPlayer.
- Carregamento de músicas via Google Drive (placeholder pronto para `index.json`).
- Fila de reprodução (QueueManager).
- Pontuação simples (ScoringEngine, stub).

## Como abrir
1. Abra o Android Studio → **Open an existing project** → selecione esta pasta.
2. Opcional: crie um `local.properties` na raiz e adicione:
   ```
   DRIVE_INDEX_URL=https://drive.google.com/uc?export=download&id=INDEX_FILE_ID
   FOLDER_ID=1tvb131xbcRHCVT5bJ4WfwJEbAPJ8yurS
   API_KEY=COLOQUE_SUA_API_KEY_AQUI_SE_FOR_USAR_OPCAO_B
   ```
3. Build: `./gradlew assembleDebug` ou pelo Android Studio.

## Estrutura
- `app/src/main/java/com/familygrandi/karaoke/...` código Kotlin
- `data/drive` integrações para Drive (Opção A/B)
- `domain` queue/score
- `ui` telas (Library/Queue/Player)

## Licenças
Este projeto usa bibliotecas sob licenças abertas (AndroidX, Media3). Verifique os termos conforme necessário.
