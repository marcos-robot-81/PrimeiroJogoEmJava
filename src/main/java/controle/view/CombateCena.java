package controle.view;

import Pesonagem.Estatisticas;
import Pesonagem.Inimigo;
import Pesonagem.Personagem;
import enums.TipoInimigo;

import java.util.Random;

public class CombateCena implements Cena {
    private static final String[] ACOES = {
            "Atacar",
            "Habilidade Especial (15 MP)",
            "Usar Poção de Vida",
            "Fugir"
    };

    private final EstadoExploracao estado;
    private final Inimigo inimigo;
    private final int inimigoX;
    private final int inimigoY;
    private final Random random = new Random();

    private int selecionado = 0;
    private String log1;
    private String log2 = "";
    private boolean finalizado = false;
    private boolean jogadorVenceu = false;

    public CombateCena(EstadoExploracao estado, Inimigo inimigo, int inimigoX, int inimigoY) {
        this.estado = estado;
        this.inimigo = inimigo;
        this.inimigoX = inimigoX;
        this.inimigoY = inimigoY;
        this.log1 = "Um " + inimigo.getNome() + " apareceu!";
    }

    @Override
    public void renderizar(TelaBuffer buffer) {
        int larguraTela = buffer.getLargura();
        int alturaTela = buffer.getAltura();

        int larguraCaixa = Math.min(Math.max(54, larguraTela - 8), 64);
        int alturaCaixa = 18;
        int x = Math.max(0, (larguraTela - larguraCaixa) / 2);
        int y = Math.max(0, (alturaTela - alturaCaixa) / 2);

        buffer.desenharCaixa(x, y, larguraCaixa, alturaCaixa, Cores.VERMELHO + Cores.NEGRITO);

        String titulo = "COMBATE POR TURNOS";
        int tituloX = x + 1 + Math.max(0, (larguraCaixa - 2 - titulo.length()) / 2);
        buffer.escreverTexto(tituloX, y + 1, titulo, Cores.AMARELO + Cores.NEGRITO);

        for (int dx = 1; dx < larguraCaixa - 1; dx++) {
            buffer.escrever(x + dx, y + 2, '─', Cores.VERMELHO);
        }

        // Status do Inimigo
        String infoInimigo = inimigo.getNome() + "  HP: " + inimigo.getHp() + "/" + inimigo.getHpMax();
        buffer.escreverTexto(x + 3, y + 3, infoInimigo, Cores.VERMELHO + Cores.NEGRITO);

        // Arte simples do inimigo à direita
        String[] arte = getArteInimigo(inimigo.getTipo());
        for (int i = 0; i < arte.length; i++) {
            buffer.escreverTexto(x + larguraCaixa - 18, y + 3 + i, arte[i], Cores.VERMELHO);
        }

        // Status do Jogador
        Personagem jogador = estado.getJogador();
        Estatisticas s = jogador.getEstatisticas();
        String infoJogador = jogador.getTipoClasse().getNomeExibicao()
                + " (Lv." + s.getLeval() + ")  HP: " + (int) s.getHp() + "/" + (int) s.getHpMax()
                + "  MP: " + (int) s.getMana() + "/" + (int) s.getManaMax();
        buffer.escreverTexto(x + 3, y + 5, infoJogador, Cores.VERDE + Cores.NEGRITO);

        // Log do turno
        buffer.escreverTexto(x + 3, y + 7, log1, Cores.AMARELO);
        if (!log2.isEmpty()) {
            buffer.escreverTexto(x + 3, y + 8, log2, Cores.CIANO);
        }

        for (int dx = 1; dx < larguraCaixa - 1; dx++) {
            buffer.escrever(x + dx, y + 10, '─', Cores.VERMELHO);
        }

        if (finalizado) {
            String fim = jogadorVenceu
                    ? "VITÓRIA! Pressione Enter para continuar..."
                    : "DERROTA! Pressione Enter para voltar ao Menu...";
            buffer.escreverTexto(x + 4, y + 13, fim, jogadorVenceu ? (Cores.VERDE + Cores.NEGRITO) : (Cores.VERMELHO + Cores.NEGRITO));
        } else {
            for (int i = 0; i < ACOES.length; i++) {
                boolean ativo = (i == selecionado);
                String texto = (ativo ? " ▶ " : "   ") + ACOES[i];
                buffer.escreverTexto(x + 3, y + 11 + i, texto, ativo ? (Cores.VERDE + Cores.NEGRITO) : Cores.BRANCO);
            }
        }
    }

    @Override
    public boolean processarEntrada(String acao, View view) {
        if (finalizado) {
            if ("ENTER".equals(acao) || "QUIT".equals(acao)) {
                if (jogadorVenceu) {
                    view.limparCamada(3);
                } else {
                    view.limparTodasCamadas();
                    view.definirCamada(0, new MenuView(false));
                }
            }
            return true;
        }

        switch (acao) {
            case "UP" -> selecionado = (selecionado - 1 + ACOES.length) % ACOES.length;
            case "DOWN" -> selecionado = (selecionado + 1) % ACOES.length;
            case "ENTER" -> executarTurno(view);
        }
        return true;
    }

    private void executarTurno(View view) {
        Personagem jogador = estado.getJogador();
        Estatisticas s = jogador.getEstatisticas();

        switch (selecionado) {
            case 0 -> { // Atacar
                int dano = Math.max(2, (int) s.getAkt() - inimigo.getDef() / 2 + random.nextInt(5));
                inimigo.receberDano(dano);
                log1 = "Você atacou e causou " + dano + " de dano!";
            }
            case 1 -> { // Habilidade Especial
                if (s.getMana() >= 15) {
                    s.setMana(s.getMana() - 15);
                    int dano = Math.max(5, (int) (s.getAkt() * 1.6f) - inimigo.getDef() / 3 + random.nextInt(6));
                    inimigo.receberDano(dano);
                    log1 = "Habilidade Especial! Causou " + dano + " de dano!";
                } else {
                    log1 = "Mana insuficiente (precisa de 15 MP)!";
                    log2 = "";
                    return;
                }
            }
            case 2 -> { // Usar Poção de Vida
                if (jogador.usarPrimeiraPocaoVida()) {
                    log1 = "Você bebeu uma Poção de Vida!";
                } else {
                    log1 = "Você não tem Poção de Vida no inventário!";
                    log2 = "";
                    return;
                }
            }
            case 3 -> { // Fugir
                if (inimigo.getTipo() == TipoInimigo.DRAGAO) {
                    log1 = "Não é possível fugir do Dragão Ancião!";
                } else {
                    estado.setAviso("Você fugiu do combate!");
                    view.limparCamada(3);
                    return;
                }
            }
        }

        // Verifica se o inimigo foi derrotado
        if (!inimigo.estaVivo()) {
            jogador.adicionarDinheiro(inimigo.getRecompensaOuro());
            jogador.ganharXp(inimigo.getRecompensaXp());
            estado.getMapa().getGrade()[inimigoY][inimigoX] = ' ';
            log2 = "Ganhou $" + inimigo.getRecompensaOuro() + " ouro e " + inimigo.getRecompensaXp() + " XP!";
            if (inimigo.getTipo() == TipoInimigo.DRAGAO) {
                log1 = "PARABÉNS! VOCÊ DERROTOU O DRAGÃO ANCIÃO!";
            }
            finalizado = true;
            jogadorVenceu = true;
            return;
        }

        // Turno do Inimigo
        int danoInimigo = Math.max(1, inimigo.getAtk() - (int) (s.getDef() / 2) + random.nextInt(4));
        s.setHp(Math.max(0, s.getHp() - danoInimigo));
        log2 = inimigo.getNome() + " atacou e causou " + danoInimigo + " de dano!";

        if (s.getHp() <= 0) {
            finalizado = true;
            jogadorVenceu = false;
        }
    }

    private String[] getArteInimigo(TipoInimigo tipo) {
        return switch (tipo) {
            case LADRAO -> new String[]{
                    "   /---\\   ",
                    "  ( -_- )  ",
                    "  /|===|\\  ",
                    "   /   \\   "
            };
            case MORCEGO -> new String[]{
                    " /\\  _  /\\ ",
                    "//\\\\(o)//\\\\",
                    "   /   \\   ",
                    "           "
            };
            case DRAGAO -> new String[]{
                    "  /\\___/\\  ",
                    " ( 0   0 ) ",
                    " /==\\V/==\\ ",
                    "  /~~~~\\   "
            };
        };
    }
}
