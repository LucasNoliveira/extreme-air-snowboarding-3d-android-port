# Extreme Air Snowboarding 3D — port Android (POC)

Port do jogo J2ME para Android sem alterar física, menus nem jogabilidade. A única mudança
funcional é a entrada: teclado do aparelho → toque.

## Estado

| Parte | Estado |
|---|---|
| Código do jogo reescrito em Java legível | Pronto e **verificado contra o bytecode original** (ver "Verificação") |
| Projeto Android (Gradle) | Escrito e conferido por checagem de tipos contra a API 33. **Ainda não foi compilado com o Android SDK nem executado em aparelho/emulador** |
| Renderização 3D, som e toque no aparelho | **Não testados.** São as partes com mais chance de precisar de ajuste na primeira execução |

## Conteúdo

```
android/        projeto Android Studio (abrir esta pasta)
  app/src/main/java/
    com/digitalchocolate/eas3d/   o jogo reescrito (25 classes)
    javax/microedition/...        camada MIDP 2.0 sobre Android (tela, fontes, imagens, som, saves)
    port/android/                 Activity, tela escalada, teclado virtual
    port/platform/                Config.java (resolução, fps), carregamento de recursos
    com/mascotcapsule/..., ru/woesss/...   motor Micro3D v3 (JL-Mod, Apache 2.0)
  app/src/main/assets/game/       recursos originais do JAR, sem alteração
verification/   teste diferencial: bytecode original x código reescrito
NAME_MAP.md     nomes ofuscados do JAR → nomes novos
```

## Como compilar

Android Studio (JDK 17) → *Open* → pasta `android/` → Run. Ou `./gradlew assembleDebug`.
Usa AGP 8.5.2, Gradle 8.7, compileSdk 34, minSdk 21, sem NDK e sem dependências externas.

## Controles

O jogo roda em retrato ou paisagem (segue a rotação do aparelho). Em retrato os controles ficam
abaixo da imagem; em paisagem, dos dois lados dela.

Há dois esquemas, trocados a qualquer momento pelo botão ⚙ → **Old mode**. A escolha fica salva.
Os dois enviam ao jogo exatamente os mesmos eventos de tecla do original, então física, menus e
regras são idênticos em qualquer um.

### Moderno (padrão)

Contextual: os botões mudam conforme a tela.

| Contexto | Botões |
|---|---|
| Menus, avisos, placares | `▲` `▼` `OK` |
| Descida | polegar esquerdo: `◀` `▶` (segurar para virar / equilibrar no corrimão). Polegar direito: `JUMP`, `NOSE` `TAIL` `INDY` (grabs, segurar no ar), `FLIP`, `SPIN` |
| Descida, utilitários | `i` rever objetivos, `II` pausa |

### Old mode

O teclado do aparelho original, com os números (os textos do jogo dizem "pressione 4 e 6"):
`◀ 4` `6 ▶` virar, `5` pular, `1` Nose Grab, `2` Tail Grab, `3` Indy, `7` Back Flip, `9` Helicopter,
`0` objetivos, `▲` `▼` `OK` menus.

### Nos dois esquemas

| Gesto | Efeito |
|---|---|
| Tocar nos cantos inferiores da imagem | soft keys, onde o jogo desenha "Select", "Back", "Yes", "No" |
| Deslizar para cima/baixo na imagem | mover a seleção |
| Tocar na imagem | confirmar / pular |
| Botão Voltar do Android | soft key direita (Back / Exit / pausa) |

Multitoque: dá para virar e pular ou fazer manobra ao mesmo tempo. Teclado físico e gamepad também
funcionam (setas, Enter, dígitos).

Textos: no esquema moderno o tutorial cita os botões da tela ("press ◀ and ▶", "key JUMP") em vez
dos números; no Old mode mostra os números originais. Vale para os cinco idiomas, porque os textos
usam marcadores que o jogo preenche. A troca passa a valer no próximo texto que o jogo montar
(próxima lição ou missão).

Limitações conhecidas do esquema moderno:
- As palavras em volta dos marcadores ("press", "key") são as originais.
- A imagem do jogo continua em 176×220 (formato retrato); em paisagem ela ocupa a altura toda e
  sobra espaço lateral, usado pelos controles.

## Verificação (física, menus e lógica)

O JAR original e o código reescrito rodam lado a lado num ambiente sem tela, com o **mesmo relógio**,
as **mesmas teclas** e os **mesmos saves**. Cada chamada de plataforma é gravada e comparada:
desenho 2D, textos, as matrizes 3D de cada objeto em cada frame, som e gravação de saves.

- 44 sessões: tutorial, carreira (12 missões), free ride, multiplayer, menus, pausa/retomada,
  primeira execução e execuções seguintes.
- **21.070.017 chamadas comparadas, todas idênticas.**
- Cobertura do código reescrito: 90% das linhas, 78% dos desvios. Nas classes de física
  (`Player`, `World`, `TerrainMesh`, `Entity`, `Vec3f`) ficaram de fora só 25 linhas de mais de 1.300,
  todas proteções de limite (índice fora da faixa, vetor de comprimento zero).
- A renomeação foi provada no bytecode: o código com nomes novos compila para o mesmo bytecode
  do código com nomes neutros, trocados só os nomes.

Para repetir (JDK 17+ e Python 3):

```
cd verification/harness
./setup.sh /caminho/do/jogo-original.jar
./suite.sh            # ~4 min
```

Rode a suíte depois de qualquer refatoração do pacote `eas3d`: ela acusa a primeira chamada diferente.

### Erros de descompilação encontrados e corrigidos

Dois o compilador recusou e dois só o teste diferencial pegou. Todos foram corrigidos lendo o bytecode.

| Onde | Erro |
|---|---|
| `Vec3f.normalize` | estrutura de laços que o descompilador não conseguiu montar |
| `TerrainMesh.findTriangle` | variáveis usadas antes de receber valor |
| `Ui.wrapTextPages` | incremento do cursor de texto no lugar errado (comia a 1ª letra das linhas) |
| `MenuState.update` | ordem trocada entre mover a seleção e avisar a interface |

### O que a verificação não cobre

- Os 10% de linhas não exercitados (maior parte: textos e condições de missões avançadas, telas de
  erro). Ali vale o resultado do descompilador, sem prova.
- Tudo que é Android: a camada MIDP, o motor 3D e o toque não passam por este teste.
- O motor 3D do aparelho original. A matemática inteira (`Util3D.sqrt/sin/cos`, `AffineTrans`) usada
  é a do JL-Mod, que pode arredondar diferente do Mascot Capsule real em algum caso.

## Decisões que afetam a fidelidade (todas em `port/platform/Config.java`)

- **25 fps fixos (`TARGET_FRAME_MS = 40`).** O jogo usa tempo variável, mas trunca posições para
  inteiro a cada frame. A 60 fps o boarder andaria alguns por cento mais devagar que a 25 (estimativa pela conta do truncamento, não medida). 40 ms é o
  valor que o próprio jogo assume ao iniciar a média de tempo de frame.
- **Tela virtual 176×220**, ampliada em múltiplos inteiros. O jogo adapta o layout à resolução; as
  imagens (splash 128×160) têm tamanho fixo.
- **Fontes do sistema Android** em tamanho equivalente. Larguras de texto diferem do aparelho
  original, então quebras de linha podem cair em pontos diferentes.

## Alterações no código do jogo além de nomes

1. Classes movidas para o pacote `com.digitalchocolate.eas3d`.
2. Nove chamadas `getClass().getResourceAsStream(...)` trocadas por `ResourceLoader.open(...)`
   (no Android um stream de asset pode devolver leituras parciais; o jogo assume leitura inteira).
3. O campo do tipo `SumeaVibra` (classe de vibração ausente do JAR, sempre `null`) virou `Object`.
4. Em `Missions.buildObjectiveTexts`, as teclas citadas nos sete textos do tutorial passam por
   `KeyNames.of(...)`. No Old mode (e no teste diferencial) ele devolve o número original.

Cerca de 30% dos campos e métodos ainda têm nome neutro (`f_h_12`, `m_n_37`), onde não deu para
afirmar a função com segurança. Estão listados em `NAME_MAP.md`.

## Pendências antes de qualquer lançamento

- Primeira execução em aparelho: conferir 3D, som MIDI, pausa/retomada e toque.
- Licença: o motor Micro3D vem do JL-Mod (Apache 2.0). Atribuição em `android/THIRD_PARTY_NOTICES.md`.
- Ícone: é o 16×16 original; precisa de arte nova.
- Vibração: o JAR não traz a implementação; o port não vibra.
