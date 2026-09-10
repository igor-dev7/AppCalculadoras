# Calculadoras — Fatec Zona Sul

App Android em Kotlin feito na disciplina de desenvolvimento mobile. Abre numa splash com a
marca da Fatec, pede login e leva a um menu com três calculadoras.

## Telas

| Tela | O que faz |
|---|---|
| `SplashActivity` | Mostra a logo da Fatec animada por 2 segundos e segue para o login |
| `LoginActivity` | Entrada do app — usuário `aluno`, senha `1234` |
| `MenuActivity` | Grade de cards: IMC, Idade, Média final e Sair |
| `ImcActivity` | IMC = peso / altura², classificado pela tabela da OMS |
| `IdadeActivity` | Idade em anos completos, convertida para meses (× 12) e dias (× 365) |
| `MediaActivity` | Média das duas notas e situação na disciplina, considerando as faltas |

Regra da média (vinda do projeto `AppMediaFinal`): aprovado com média **≥ 6** e no máximo
**20 faltas**. Quando o aluno é aprovado, cai confete na tela.

## Como está construído

- Layouts em XML (`ConstraintLayout` + `LinearLayout`) e `findViewById`, sem Compose.
- Cores, textos e estilos centralizados em `res/values`.
- Ícones: Material Symbols oficiais.
- Fonte: Coolvetica (`res/font`).
- `Animacoes.kt` — entrada escalonada dos elementos de cada tela.
- `ConfeteView.kt` — confete desenhado no `Canvas`, sem biblioteca externa.
- `logo_fatec_anim.xml` — `AnimatedVectorDrawable` que revela a marca peça por peça.

## Rodando o projeto

Abra no Android Studio e rode normalmente. Pela linha de comando:

```bash
JAVA_HOME=~/Library/Java/JavaVirtualMachines/jbr-21.0.11/Contents/Home ./gradlew :app:assembleDebug
```

> O JBR que vem no Android Studio é Java 25 e o Gradle 8.13 não lê essa versão
> (`IllegalArgumentException: 25.0.2`). Por isso o build usa o JDK 21.

O `build.gradle.kts` raiz manda os arquivos intermediários para `~/AndroidBuilds/AppIdade/`,
porque o projeto vive num volume FAT32 onde o macOS cria arquivos-sombra `._nome` que quebram
o `packageDebugResources`. O APK sai em:

```
~/AndroidBuilds/AppIdade/app/outputs/apk/debug/app-debug.apk
```
