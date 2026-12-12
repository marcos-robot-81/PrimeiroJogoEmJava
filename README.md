# Derrote o Dragão

RPG de terminal em **Java 25** inspirado em **D&D** e jogos clássicos top-down (como Pokémon antigo), com interface colorida via **JLine 3**, sistema de **5 camadas de cenas sobrepostas** e **5 fases conectadas (`200x300`)**.

---

## Requisitos

- **Java 25 (JDK 25+)** instalado no `PATH`
- Terminal com suporte a cores ANSI (Windows Terminal, PowerShell, CMD atualizado, Zed ou Linux/Debian)

---

## Como rodar

### Windows (PowerShell / CMD / Zed)
```powershell
.\rpg run      # Compila e executa o jogo
.\rpg build    # Apenas compila
.\rpg clean    # Limpa a pasta target/
```

### Linux (Debian / Ubuntu)
```bash
chmod +x rpg   # Apenas na primeira vez
./rpg run      # Compila e executa o jogo
./rpg build    # Apenas compila
./rpg clean    # Limpa a pasta target/
```

---

## Controles

| Tecla | Ação |
|---|---|
| `↑` `↓` `←` `→` ou `W` `A` `S` `D` | Navegar nos menus / Mover o personagem no mapa |
| `Enter` | Confirmar opção |
| `I` | Abrir Inventário (HUD) |
| `M` | Abrir / Fechar Menu de Pausa (sobreposição na Camada 3) |
| `Q` | Voltar / Sair |

---

## Arquitetura do Projeto

### Sistema de 5 Camadas (`controle.view`)
O gerenciador `View` mantém 5 camadas fixas (`0` a `4`) renderizadas em ordem sobre um `TelaBuffer` 2D em memória (sem piscar a tela):

- **Camada 0**: `MapaCena` — desenha a câmera visível do mapa `200x300`.
- **Camada 1**: `JogadorCena` — desenha o jogador (`@`) e processa o movimento.
- **Camada 2**: `HudCena` — exibe Classe, `♥ HP`, `★ MP`, `$ Ouro`, `[I] Inventário` e coordenadas.
- **Camada 3**: Reservada para telas sobrepostas (ex.: `MenuView` de pausa, Inventário).
- **Camada 4**: Reservada para diálogos/alertas futuros.

### Classes Jogáveis (`enums.TipoClasse` + `Pesonagem.jogavel`)
- **Cavaleiro** — Alta defesa e vida.
- **Mago** — Grande reserva de mana e poder arcano.
- **Arqueiro** — Alta agilidade e ataques precisos.
- **Ladino** — Máxima agilidade e ataques rápidos.

### As 5 Fases Conectadas (`enums.TipoMapa` + `mapa`)
Cada mapa tem tamanho `200x300` e possui passagens (`>` avança, `<` volta):

1. **Vila de Pedra Alta** (`MapaVila`)
2. **Floresta Sombria** (`MapaFloresta`)
3. **Castelo em Ruínas** (`MapaCastelo`)
4. **Caverna dos Ecoantes** (`MapaCaverna`)
5. **Masmorra do Dragão** (`MapaMasmorra` — inspirada em masmorras de D&D)

---

## Legenda do Mapa

| Símbolo | Significado |
|---|---|
| `@` | Jogador |
| `>` / `<` | Passagem para a próxima fase / fase anterior |
| `#` / `T` / `O` / `^` | Parede / Árvore / Pilar / Estalagmite |
| `H` / `+` | Casa / Porta |
| `~` / `=` | Água / Ponte |
| `*` / `$` | Tocha ou Cristal / Baú de Tesouro |
| `!` | Armadilha |
| `D` | Dragão (Boss Final) |
