package controle.view;

import org.jline.keymap.BindingReader;
import org.jline.keymap.KeyMap;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;
import java.io.PrintWriter;

public class MenuView {
    private static final String[] OPCOES = {
            "Novo Jogo (Criar Personagem)",
            "Explorar (Masmorra / Floresta)",
            "Ver Itens",
            "Sair"
    };

    private static final String LIMPAR_TELA = "\u001B[2J\u001B[H";
    private static final String ESCONDER_CURSOR = "\u001B[?25l";
    private static final String MOSTRAR_CURSOR = "\u001B[?25h";

    public void iniciar() {
        try (Terminal terminal = TerminalBuilder.builder().system(true).build()) {
            terminal.enterRawMode();
            PrintWriter out = terminal.writer();
            BindingReader reader = new BindingReader(terminal.reader());
            KeyMap<String> keyMap = criarKeyMap();

            int selecionado = 0;
            String mensagem = "";
            boolean rodando = true;

            out.print(ESCONDER_CURSOR);
            out.flush();

            try {
                while (rodando) {
                    desenharMenu(terminal, out, selecionado, mensagem);
                    String acao = reader.readBinding(keyMap);

                    if (acao == null) {
                        continue;
                    }

                    switch (acao) {
                        case "UP" -> {
                            selecionado = (selecionado - 1 + OPCOES.length) % OPCOES.length;
                            mensagem = "";
                        }
                        case "DOWN" -> {
                            selecionado = (selecionado + 1) % OPCOES.length;
                            mensagem = "";
                        }
                        case "ENTER" -> {
                            switch (selecionado) {
                                case 0 -> mensagem = Cores.VERDE + "[Em breve] Tela de criação de personagem!" + Cores.RESET;
                                case 1 -> mensagem = Cores.CIANO + "[Em breve] Exploração (Masmorra, Floresta...)" + Cores.RESET;
                                case 2 -> mensagem = Cores.AMARELO + "[Em breve] Inventário e Banco de Itens!" + Cores.RESET;
                                case 3 -> rodando = false;
                            }
                        }
                        case "QUIT" -> rodando = false;
                    }
                }
            } finally {
                out.print(LIMPAR_TELA + MOSTRAR_CURSOR);
                out.println(Cores.ROXO + "Até a próxima, aventureiro!" + Cores.RESET);
                out.flush();
            }
        } catch (IOException e) {
            System.err.println("Erro ao inicializar o terminal: " + e.getMessage());
        }
    }

    private KeyMap<String> criarKeyMap() {
        KeyMap<String> keyMap = new KeyMap<>();
        keyMap.bind("UP", "\u001B[A", "\u001BOA", "w", "W", "k");
        keyMap.bind("DOWN", "\u001B[B", "\u001BOB", "s", "S", "j");
        keyMap.bind("ENTER", "\r", "\n");
        keyMap.bind("QUIT", "q", "Q");
        return keyMap;
    }

    private void desenharMenu(Terminal terminal, PrintWriter out, int selecionado, String mensagem) {
        int larguraTela = terminal.getWidth() > 0 ? terminal.getWidth() : 80;
        int alturaTela = terminal.getHeight() > 0 ? terminal.getHeight() : 24;

        int larguraCaixa = Math.min(Math.max(44, larguraTela - 10), 60);
        int larguraInterna = larguraCaixa - 2;

        // Altura aproximada do bloco: borda + titulo + divisor + opcoes + divisor + ajuda + mensagem
        int alturaConteudo = 7 + OPCOES.length + (mensagem.isEmpty() ? 0 : 2);
        int espacoTopo = Math.max(0, (alturaTela - alturaConteudo) / 2);
        int margemEsquerda = Math.max(0, (larguraTela - larguraCaixa) / 2);
        String pad = " ".repeat(margemEsquerda);

        StringBuilder sb = new StringBuilder();
        sb.append(LIMPAR_TELA);
        sb.append("\n".repeat(espacoTopo));

        // Topo da caixa
        sb.append(pad).append(Cores.AMARELO).append(Cores.NEGRITO)
          .append("╔").append("═".repeat(larguraInterna)).append("╗")
          .append(Cores.RESET).append("\n");

        // Título centralizado
        String titulo = "DERROTE O DRAGÃO";
        sb.append(pad).append(Cores.AMARELO).append("║").append(Cores.RESET)
          .append(Cores.VERMELHO).append(Cores.NEGRITO)
          .append(centralizarTexto(titulo, larguraInterna))
          .append(Cores.RESET)
          .append(Cores.AMARELO).append("║").append(Cores.RESET).append("\n");

        // Divisor
        sb.append(pad).append(Cores.AMARELO)
          .append("╠").append("═".repeat(larguraInterna)).append("╣")
          .append(Cores.RESET).append("\n");

        // Linha em branco
        sb.append(pad).append(Cores.AMARELO).append("║").append(Cores.RESET)
          .append(" ".repeat(larguraInterna))
          .append(Cores.AMARELO).append("║").append(Cores.RESET).append("\n");

        // Opções
        for (int i = 0; i < OPCOES.length; i++) {
            boolean ativo = (i == selecionado);
            String prefixo = ativo ? "  ▶ " : "    ";
            String texto = prefixo + OPCOES[i];
            String linhaFormatada = ajustarLargura(texto, larguraInterna);

            sb.append(pad).append(Cores.AMARELO).append("║").append(Cores.RESET);
            if (ativo) {
                sb.append(Cores.VERDE).append(Cores.NEGRITO).append(linhaFormatada).append(Cores.RESET);
            } else {
                sb.append(Cores.BRANCO).append(linhaFormatada).append(Cores.RESET);
            }
            sb.append(Cores.AMARELO).append("║").append(Cores.RESET).append("\n");
        }

        // Linha em branco
        sb.append(pad).append(Cores.AMARELO).append("║").append(Cores.RESET)
          .append(" ".repeat(larguraInterna))
          .append(Cores.AMARELO).append("║").append(Cores.RESET).append("\n");

        // Rodapé da caixa
        sb.append(pad).append(Cores.AMARELO).append(Cores.NEGRITO)
          .append("╚").append("═".repeat(larguraInterna)).append("╝")
          .append(Cores.RESET).append("\n");

        // Dica de controles
        String dica = "Use ↑/↓ (ou W/S) e Enter • Q para sair";
        sb.append(pad).append(Cores.CIANO).append(centralizarTexto(dica, larguraCaixa)).append(Cores.RESET).append("\n");

        // Mensagem de status (se houver)
        if (!mensagem.isEmpty()) {
            sb.append("\n").append(pad).append(mensagem).append("\n");
        }

        out.print(sb);
        out.flush();
    }

    private String centralizarTexto(String texto, int largura) {
        if (texto.length() >= largura) {
            return texto.substring(0, largura);
        }
        int esq = (largura - texto.length()) / 2;
        int dir = largura - texto.length() - esq;
        return " ".repeat(esq) + texto + " ".repeat(dir);
    }

    private String ajustarLargura(String texto, int largura) {
        if (texto.length() >= largura) {
            return texto.substring(0, largura);
        }
        return texto + " ".repeat(largura - texto.length());
    }
}
