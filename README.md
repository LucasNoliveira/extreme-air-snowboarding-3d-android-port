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

## Controles e tela

Há dois modos, trocados dentro do próprio menu do jogo: o item **Old mode On/Off**, logo abaixo de
"Sound" (menu principal e menu de pausa). O jogo reinicia ao trocar, porque ele lê o tamanho da tela
uma única vez, ao iniciar. A escolha fica salva. Os dois modos enviam ao jogo os mesmos eventos de
tecla do original, então física e regras são idênticas.

### Moderno (padrão)

- **Tela cheia em paisagem.** O jogo desenha numa tela virtual larga, dimensionada a partir da
  superfície real do aparelho e ampliada por um fator inteiro. Nas bordas esquerda e direita fica
  uma margem de segurança (recorte da câmera, cantos arredondados, mínimo de 2,5% da altura) para
  que os rótulos que o jogo desenha nos cantos ("Yes", "No", "Select", "Back") não sejam cortados;
  a margem é preenchida prolongando as colunas de pixels das bordas. O 3D mantém o campo de visão
  vertical da tela original e mostra mais nas laterais.
- **Controles translúcidos sobre a imagem**, como nos jogos atuais:

| Contexto | Controles |
|---|---|
| Descida, polegar esquerdo | manche flutuante: toque em qualquer ponto da metade esquerda e arraste para os lados para virar / equilibrar no corrimão |
| Descida, polegar direito | `JUMP` grande; em arco ao redor: `NOSE` `TAIL` `INDY` (grabs, segurar no ar), `FLIP`, `SPIN` |
| Descida, topo | `i` rever objetivos, `II` pausa |
| Tela inicial, menus, avisos, placares | nenhum botão: **tocar num item da lista escolhe aquele item**; tocar fora de uma lista continua (texto, aviso); os cantos inferiores acionam "Select", "Back", "Yes", "No"; arrastar para cima/baixo rola listas mais longas que a tela |

### Old mode

Tela original 176×220 (retrato ou paisagem) com o teclado do aparelho ao redor da imagem:
`◀ 4` `6 ▶` virar, `5` pular, `1` Nose Grab, `2` Tail Grab, `3` Indy, `7` Back Flip, `9` Helicopter,
`0` objetivos, `▲` `▼` `OK` menus.

### Nos dois modos

| Gesto | Efeito |
|---|---|
| Tocar nos cantos inferiores da imagem | soft keys, onde o jogo desenha "Select", "Back", "Yes", "No" |
| Arrastar para cima/baixo na imagem | mover a seleção, um item por passo |
| Tocar na imagem | confirmar / pular |
| Botão Voltar do Android | soft key direita (Back / Exit / pausa) |

Teclado físico e gamepad também funcionam (setas, Enter, dígitos).

Textos: no modo moderno o tutorial cita os controles da tela ("press ◀ and ▶", "key JUMP") em vez
dos números; no Old mode mostra os números originais. As palavras em volta ("press", "key") são as
originais.

O que a tela larga muda e o que não muda:
- A simulação não depende do tamanho da tela: no ambiente de teste, as mesmas sessões em 176×220,
  440×204, 480×216 e 534×240 renderizam exatamente o mesmo número de objetos 3D por sessão.
- As duas imagens de tela inteira foram adaptadas à tela larga (`port/platform/Widescreen.java`):
  a arte de abertura (128×160) é ampliada até a altura da tela e centralizada, sobre uma cópia
  desfocada dela mesma cobrindo as laterais; a faixa de gelo do fundo dos menus (128×68) se repete por toda a
  largura, espelhada a cada cópia. Logos, menus e HUD já se centralizavam ou adaptavam sozinhos.
- O enquadramento 3D mais largo nunca existiu no original: objetos podem surgir nas laterais
  mais perto do que em 176×220. Só dá para avaliar no aparelho.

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

## Decisões que afetam a fidelidade (em `port/platform/Config.java` e `GameActivity.configureScreen`)

- **25 fps fixos (`TARGET_FRAME_MS = 40`).** O jogo usa tempo variável, mas trunca posições para
  inteiro a cada frame. A 60 fps o boarder andaria alguns por cento mais devagar que a 25 (estimativa pela conta do truncamento, não medida). 40 ms é o
  valor que o próprio jogo assume ao iniciar a média de tempo de frame.
- **Tela virtual**: 176×220 no Old mode; no modo moderno, larga o bastante para cobrir o display
  (altura perto de 220 linhas). Sempre ampliada por fator inteiro.
- **Fontes do sistema Android** em tamanho equivalente. Larguras de texto diferem do aparelho
  original, então quebras de linha podem cair em pontos diferentes.

## Alterações no código do jogo além de nomes

1. Classes movidas para o pacote `com.digitalchocolate.eas3d`.
2. Nove chamadas `getClass().getResourceAsStream(...)` trocadas por `ResourceLoader.open(...)`
   (no Android um stream de asset pode devolver leituras parciais; o jogo assume leitura inteira).
3. O campo do tipo `SumeaVibra` (classe de vibração ausente do JAR, sempre `null`) virou `Object`.
4. Em `Missions.buildObjectiveTexts`, as teclas citadas nos sete textos do tutorial passam por
   `KeyNames.of(...)`. No Old mode (e no teste diferencial) ele devolve o número original.
5. Em `ExtremeAirSnowboarding3D`, os dois desenhos de imagem de tela inteira (abertura e fundo dos
   menus) passam por `Widescreen.drawSplash` / `drawMenuBackdrop`. No Old mode (e no teste
   diferencial) eles fazem a chamada original.
6. Em `MenuState`, a lista que contém o ajuste de som ganha o item "Old mode" (`PortSettings`).
   No teste diferencial o item não existe, e os menus são os originais.
7. Em `Ui.paintList`, o jogo informa a posição de cada linha da lista (`MenuTouch`), para o toque
   saber em que item o dedo caiu. Só registra; não muda o que é desenhado.

Cerca de 30% dos campos e métodos ainda têm nome neutro (`f_h_12`, `m_n_37`), onde não deu para
afirmar a função com segurança. Estão listados em `NAME_MAP.md`.

## Pendências antes de qualquer lançamento

- Primeira execução em aparelho: conferir 3D, som MIDI, pausa/retomada e toque.
- Licença: o motor Micro3D vem do JL-Mod (Apache 2.0). Atribuição em `android/THIRD_PARTY_NOTICES.md`.
- Ícone: é o 16×16 original; precisa de arte nova.
- Vibração: o JAR não traz a implementação; o port não vibra.
