package controle.view;

import Pesonagem.Personagem;
import ites.Iten;

public class LojaCena implements Cena {
    private static class Oferta {
        final String nome;
        final String tipo;
        final float bonus;
        final int preco;
        final String descricao;

        Oferta(String nome, String tipo, float bonus, int preco, String descricao) {
            this.nome = nome;
            this.tipo = tipo;
            this.bonus = bonus;
            this.preco = preco;
            this.descricao = descricao;
        }

        Iten criarItem() {
            Iten item = new Iten(nome, tipo);
            switch (tipo) {
                case "pocao_hp" -> item.setHpBonos(bonus);
                case "pocao_mana" -> item.setManaBonos(bonus);
                case "atk" -> item.setAtkBonos(bonus);
                case "def" -> item.setDefBonos(bonus);
            }
            return item;
        }
    }

    private static final Oferta[] OFERTAS = {
            new Oferta("Poção de Vida", "pocao_hp", 40, 15, "+40 HP"),
            new Oferta("Poção de Mana", "pocao_mana", 30, 15, "+30 MP"),
            new Oferta("Espada de Ferro", "atk", 5, 40, "+5 ATK"),
            new Oferta("Escudo de Carvalho", "def", 4, 35, "+4 DEF")
    };

    private final EstadoExploracao estado;
    private int selecionado = 0;
    private String mensagem = "Bem-vindo, aventureiro! O que deseja comprar?";

    public LojaCena(EstadoExploracao estado) {
        this.estado = estado;
    }

    @Override
    public void renderizar(TelaBuffer buffer) {
        int larguraTela = buffer.getLargura();
        int alturaTela = buffer.getAltura();

        int larguraCaixa = Math.min(Math.max(50, larguraTela - 10), 60);
        int alturaCaixa = 10 + OFERTAS.length;
        int x = Math.max(0, (larguraTela - larguraCaixa) / 2);
        int y = Math.max(0, (alturaTela - alturaCaixa) / 2);

        buffer.desenharCaixa(x, y, larguraCaixa, alturaCaixa, Cores.ROXO + Cores.NEGRITO);

        String titulo = "MERCADOR DA VILA  |  Ouro: $" + estado.getJogador().getDinheiro();
        int tituloX = x + 1 + Math.max(0, (larguraCaixa - 2 - titulo.length()) / 2);
        buffer.escreverTexto(tituloX, y + 1, titulo, Cores.AMARELO + Cores.NEGRITO);

        for (int dx = 1; dx < larguraCaixa - 1; dx++) {
            buffer.escrever(x + dx, y + 2, '─', Cores.ROXO);
        }

        for (int i = 0; i < OFERTAS.length; i++) {
            Oferta o = OFERTAS[i];
            boolean ativo = (i == selecionado);
            String linha = String.format("%s%-20s (%s)  -  $%d",
                    ativo ? " ▶ " : "   ", o.nome, o.descricao, o.preco);
            buffer.escreverTexto(x + 2, y + 4 + i, linha, ativo ? (Cores.VERDE + Cores.NEGRITO) : Cores.BRANCO);
        }

        buffer.escreverTexto(x + 2, y + 6 + OFERTAS.length, mensagem, Cores.CIANO);

        String dica = "↑/↓: Escolher • Enter: Comprar • Q: Sair da Loja";
        int dicaX = x + Math.max(0, (larguraCaixa - dica.length()) / 2);
        buffer.escreverTexto(dicaX, y + alturaCaixa, dica, Cores.CIANO);
    }

    @Override
    public boolean processarEntrada(String acao, View view) {
        switch (acao) {
            case "UP" -> selecionado = (selecionado - 1 + OFERTAS.length) % OFERTAS.length;
            case "DOWN" -> selecionado = (selecionado + 1) % OFERTAS.length;
            case "ENTER" -> {
                Oferta oferta = OFERTAS[selecionado];
                Personagem jogador = estado.getJogador();
                if (jogador.gastarDinheiro(oferta.preco)) {
                    jogador.adicionarItem(oferta.criarItem());
                    mensagem = "Comprou " + oferta.nome + "! (Abra com I)";
                } else {
                    mensagem = "Ouro insuficiente para " + oferta.nome + "!";
                }
            }
            case "QUIT", "MENU" -> view.limparCamada(3);
        }
        return true;
    }
}
