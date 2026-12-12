package controle.view;

import Pesonagem.Personagem;
import ites.Iten;

import java.util.List;

public class InventarioCena implements Cena {
    private final EstadoExploracao estado;
    private int selecionado = 0;
    private String mensagem = "";

    public InventarioCena(EstadoExploracao estado) {
        this.estado = estado;
    }

    @Override
    public void renderizar(TelaBuffer buffer) {
        Personagem jogador = estado.getJogador();
        List<Iten> itens = jogador.getInventario();

        int larguraTela = buffer.getLargura();
        int alturaTela = buffer.getAltura();

        int larguraCaixa = Math.min(Math.max(48, larguraTela - 10), 58);
        int linhasVisiveis = Math.max(4, Math.min(10, itens.size()));
        int alturaCaixa = 9 + linhasVisiveis;
        int x = Math.max(0, (larguraTela - larguraCaixa) / 2);
        int y = Math.max(0, (alturaTela - alturaCaixa) / 2);

        buffer.desenharCaixa(x, y, larguraCaixa, alturaCaixa, Cores.CIANO + Cores.NEGRITO);

        String titulo = "INVENTÁRIO (" + itens.size() + " itens)";
        int tituloX = x + 1 + Math.max(0, (larguraCaixa - 2 - titulo.length()) / 2);
        buffer.escreverTexto(tituloX, y + 1, titulo, Cores.AMARELO + Cores.NEGRITO);

        for (int dx = 1; dx < larguraCaixa - 1; dx++) {
            buffer.escrever(x + dx, y + 2, '─', Cores.CIANO);
        }

        if (itens.isEmpty()) {
            buffer.escreverTexto(x + 4, y + 4, "Sua mochila está vazia.", Cores.BRANCO);
        } else {
            if (selecionado >= itens.size()) {
                selecionado = itens.size() - 1;
            }
            for (int i = 0; i < Math.min(itens.size(), 10); i++) {
                Iten item = itens.get(i);
                boolean ativo = (i == selecionado);
                String texto = (ativo ? " ▶ " : "   ") + item.getNomeIten() + " [" + item.getTipo() + "]";
                buffer.escreverTexto(x + 2, y + 4 + i, texto, ativo ? (Cores.VERDE + Cores.NEGRITO) : Cores.BRANCO);
            }
        }

        if (!mensagem.isEmpty()) {
            buffer.escreverTexto(x + 2, y + 5 + linhasVisiveis, mensagem, Cores.AMARELO);
        }

        String dica = "↑/↓: Escolher • Enter: Usar/Equipar • I/Q: Fechar";
        int dicaX = x + Math.max(0, (larguraCaixa - dica.length()) / 2);
        buffer.escreverTexto(dicaX, y + alturaCaixa, dica, Cores.CIANO);
    }

    @Override
    public boolean processarEntrada(String acao, View view) {
        List<Iten> itens = estado.getJogador().getInventario();
        switch (acao) {
            case "UP" -> {
                if (!itens.isEmpty()) {
                    selecionado = (selecionado - 1 + itens.size()) % itens.size();
                }
            }
            case "DOWN" -> {
                if (!itens.isEmpty()) {
                    selecionado = (selecionado + 1) % itens.size();
                }
            }
            case "ENTER" -> {
                if (!itens.isEmpty()) {
                    mensagem = estado.getJogador().usarItem(selecionado);
                    if (selecionado >= itens.size() && selecionado > 0) {
                        selecionado = itens.size() - 1;
                    }
                }
            }
            case "INVENTARIO", "QUIT", "MENU" -> view.limparCamada(3);
        }
        return true;
    }
}
