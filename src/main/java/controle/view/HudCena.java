package controle.view;

import Pesonagem.Estatisticas;
import Pesonagem.Personagem;

public class HudCena implements Cena {
    private final EstadoExploracao estado;
    private String aviso = "";

    public HudCena(EstadoExploracao estado) {
        this.estado = estado;
    }

    @Override
    public void renderizar(TelaBuffer buffer) {
        int largura = buffer.getLargura();
        int altura = buffer.getAltura();

        Personagem jogador = estado.getJogador();
        Estatisticas stats = jogador.getEstatisticas();

        // Barra superior: Classe, Vida, Mana, Dinheiro e botão de Inventário
        buffer.preencherRetangulo(0, 0, largura, 1, ' ', Cores.RESET);

        String classe = " [" + jogador.getTipoClasse().getNomeExibicao() + "] ";
        String vida = "♥ HP: " + (int) stats.getHp() + "/" + (int) stats.getHpMax() + " ";
        String mana = "| ★ MP: " + (int) stats.getMana() + "/" + (int) stats.getManaMax() + " ";
        String dinheiro = "| $ Ouro: " + jogador.getDinheiro() + " ";
        String botaoInventario = " [I] Inventário ";

        int col = 0;
        buffer.escreverTexto(col, 0, classe, Cores.ROXO + Cores.NEGRITO);
        col += classe.length();
        buffer.escreverTexto(col, 0, vida, Cores.VERDE + Cores.NEGRITO);
        col += vida.length();
        buffer.escreverTexto(col, 0, mana, Cores.AZUL + Cores.NEGRITO);
        col += mana.length();
        buffer.escreverTexto(col, 0, dinheiro, Cores.AMARELO + Cores.NEGRITO);
        col += dinheiro.length();

        int posBotao = Math.max(col + 1, largura - botaoInventario.length());
        buffer.escreverTexto(posBotao, 0, botaoInventario, Cores.CIANO + Cores.NEGRITO);

        // Barra inferior: Mapa, posição e controles
        buffer.preencherRetangulo(0, altura - 1, largura, 1, ' ', Cores.RESET);
        String rodape = aviso.isEmpty()
                ? " " + estado.getMapa().getNome() + " (" + estado.getJogadorX() + "," + estado.getJogadorY() + ") | Setas/WASD: Mover | M: Menu | Q: Sair"
                : " " + aviso;
        buffer.escreverTexto(0, altura - 1, rodape, aviso.isEmpty() ? Cores.BRANCO : Cores.AMARELO);
    }

    @Override
    public boolean processarEntrada(String acao, View view) {
        aviso = "";
        return switch (acao) {
            case "INVENTARIO" -> {
                aviso = "[Em breve] Inventário será aberto na Camada 3!";
                yield true;
            }
            case "MENU" -> {
                view.definirCamada(3, new MenuView(true));
                yield true;
            }
            default -> false;
        };
    }
}
