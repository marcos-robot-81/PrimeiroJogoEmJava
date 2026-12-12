package controle.view;

import org.jline.keymap.BindingReader;
import org.jline.keymap.KeyMap;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;
import java.io.PrintWriter;

public class View {
    public static final int MAX_CAMADAS = 5;

    private static final String LIMPAR_TELA = "\u001B[2J\u001B[H";
    private static final String ESCONDER_CURSOR = "\u001B[?25l";
    private static final String MOSTRAR_CURSOR = "\u001B[?25h";

    private final Cena[] camadas = new Cena[MAX_CAMADAS];
    private boolean rodando = true;

    public void definirCamada(int indice, Cena cena) {
        if (indice >= 0 && indice < MAX_CAMADAS) {
            camadas[indice] = cena;
        }
    }

    public void limparCamada(int indice) {
        if (indice >= 0 && indice < MAX_CAMADAS) {
            camadas[indice] = null;
        }
    }

    public void limparTodasCamadas() {
        for (int i = 0; i < MAX_CAMADAS; i++) {
            camadas[i] = null;
        }
    }

    public Cena getCamada(int indice) {
        if (indice >= 0 && indice < MAX_CAMADAS) {
            return camadas[indice];
        }
        return null;
    }

    public void encerrar() {
        rodando = false;
    }

    public void iniciar(Cena cenaInicial) {
        limparTodasCamadas();
        definirCamada(0, cenaInicial);

        try (Terminal terminal = TerminalBuilder.builder().system(true).build()) {
            terminal.enterRawMode();
            PrintWriter out = terminal.writer();
            BindingReader reader = new BindingReader(terminal.reader());
            KeyMap<String> keyMap = criarKeyMap();

            out.print(LIMPAR_TELA + ESCONDER_CURSOR);
            out.flush();

            try {
                while (rodando && temAlgumaCena()) {
                    int largura = terminal.getWidth() > 0 ? terminal.getWidth() : 80;
                    int altura = terminal.getHeight() > 0 ? terminal.getHeight() : 24;

                    TelaBuffer buffer = new TelaBuffer(largura, altura);
                    for (int i = 0; i < MAX_CAMADAS; i++) {
                        if (camadas[i] != null) {
                            camadas[i].renderizar(buffer);
                        }
                    }

                    out.print(buffer.renderizarParaString());
                    out.flush();

                    String acao = reader.readBinding(keyMap);
                    if (acao != null) {
                        for (int i = MAX_CAMADAS - 1; i >= 0; i--) {
                            if (camadas[i] != null) {
                                boolean consumiu = camadas[i].processarEntrada(acao, this);
                                if (consumiu) {
                                    break;
                                }
                            }
                        }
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

    private boolean temAlgumaCena() {
        for (Cena cena : camadas) {
            if (cena != null) {
                return true;
            }
        }
        return false;
    }

    private KeyMap<String> criarKeyMap() {
        KeyMap<String> keyMap = new KeyMap<>();
        keyMap.bind("UP", "\u001B[A", "\u001BOA", "w", "W");
        keyMap.bind("DOWN", "\u001B[B", "\u001BOB", "s", "S");
        keyMap.bind("RIGHT", "\u001B[C", "\u001BOC", "d", "D");
        keyMap.bind("LEFT", "\u001B[D", "\u001BOD", "a", "A");
        keyMap.bind("ENTER", "\r", "\n");
        keyMap.bind("INVENTARIO", "i", "I");
        keyMap.bind("MENU", "m", "M");
        keyMap.bind("QUIT", "q", "Q");
        return keyMap;
    }
}
