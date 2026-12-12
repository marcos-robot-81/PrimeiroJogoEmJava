package controle.view;

import Pesonagem.Estatisticas;
import Pesonagem.Personagem;
import enums.TipoClasse;
import enums.TipoMapa;

public class SelecaoClasseCena implements Cena {
    private final TipoClasse[] classes = TipoClasse.values();
    private int selecionado = 0;

    @Override
    public void renderizar(TelaBuffer buffer) {
        int larguraTela = buffer.getLargura();
        int alturaTela = buffer.getAltura();

        int larguraMenu = 46;
        int larguraRetrato = 24;
        int espacoEntre = 2;
        int larguraTotal = larguraMenu + espacoEntre + larguraRetrato;
        int alturaCaixa = 14;

        // Se o terminal for estreito, mostra só a caixa principal
        boolean mostrarRetrato = larguraTela >= larguraTotal + 2;
        int inicioX = mostrarRetrato
                ? Math.max(0, (larguraTela - larguraTotal) / 2)
                : Math.max(0, (larguraTela - larguraMenu) / 2);
        int inicioY = Math.max(0, (alturaTela - alturaCaixa) / 2);

        // === Caixa da esquerda: Lista de classes + atributos ===
        buffer.desenharCaixa(inicioX, inicioY, larguraMenu, alturaCaixa, Cores.AMARELO + Cores.NEGRITO);

        String titulo = "ESCOLHA SUA CLASSE";
        int tituloX = inicioX + 1 + Math.max(0, (larguraMenu - 2 - titulo.length()) / 2);
        buffer.escreverTexto(tituloX, inicioY + 1, titulo, Cores.VERMELHO + Cores.NEGRITO);

        for (int dx = 1; dx < larguraMenu - 1; dx++) {
            buffer.escrever(inicioX + dx, inicioY + 2, '─', Cores.AMARELO);
        }

        for (int i = 0; i < classes.length; i++) {
            boolean ativo = (i == selecionado);
            String texto = (ativo ? " ▶ " : "   ") + classes[i].getNomeExibicao();
            String cor = ativo ? (Cores.VERDE + Cores.NEGRITO) : Cores.BRANCO;
            buffer.escreverTexto(inicioX + 2, inicioY + 4 + i, texto, cor);
        }

        int linhaDiv = inicioY + 9;
        for (int dx = 1; dx < larguraMenu - 1; dx++) {
            buffer.escrever(inicioX + dx, linhaDiv, '─', Cores.AMARELO);
        }

        TipoClasse atual = classes[selecionado];
        Personagem preview = atual.criar(atual.getNomeExibicao());
        Estatisticas s = preview.getEstatisticas();

        String desc = atual.getDescricao();
        int maxDesc = larguraMenu - 4;
        if (desc.length() > maxDesc) {
            desc = desc.substring(0, maxDesc - 3) + "...";
        }
        buffer.escreverTexto(inicioX + 2, linhaDiv + 1, desc, Cores.CIANO);

        String statsLinha = String.format(
                "HP:%d MP:%d ATK:%d DEF:%d AGI:%d",
                (int) s.getHpMax(), (int) s.getManaMax(),
                (int) s.getAkt(), (int) s.getDef(), (int) s.getAgilidade()
        );
        buffer.escreverTexto(inicioX + 2, linhaDiv + 3, statsLinha, Cores.VERDE + Cores.NEGRITO);

        // === Caixa da direita: Retrato ASCII da classe ===
        if (mostrarRetrato) {
            int retratoX = inicioX + larguraMenu + espacoEntre;
            buffer.desenharCaixa(retratoX, inicioY, larguraRetrato, alturaCaixa, Cores.CIANO + Cores.NEGRITO);

            String nomeClasse = atual.getNomeExibicao().toUpperCase();
            int nomeX = retratoX + 1 + Math.max(0, (larguraRetrato - 2 - nomeClasse.length()) / 2);
            buffer.escreverTexto(nomeX, inicioY + 1, nomeClasse, Cores.AMARELO + Cores.NEGRITO);

            for (int dx = 1; dx < larguraRetrato - 1; dx++) {
                buffer.escrever(retratoX + dx, inicioY + 2, '─', Cores.CIANO);
            }

            String[] arte = getArteClasse(atual);
            String corArte = getCorClasse(atual);
            int arteInicioY = inicioY + 3 + Math.max(0, (alturaCaixa - 4 - arte.length) / 2);

            for (int i = 0; i < arte.length; i++) {
                String linha = arte[i];
                int linhaX = retratoX + 1 + Math.max(0, (larguraRetrato - 2 - linha.length()) / 2);
                buffer.escreverTexto(linhaX, arteInicioY + i, linha, corArte);
            }
        }

        // Dica de controles abaixo das caixas
        String dica = "↑/↓: Escolher • Enter: Confirmar • Q: Voltar";
        int larguraDicaBase = mostrarRetrato ? larguraTotal : larguraMenu;
        int dicaX = inicioX + Math.max(0, (larguraDicaBase - dica.length()) / 2);
        buffer.escreverTexto(dicaX, inicioY + alturaCaixa, dica, Cores.CIANO);
    }

    private String[] getArteClasse(TipoClasse classe) {
        return switch (classe) {
            case CAVALEIRO -> new String[]{
                    "    [===]    ",
                    "    (o_o)  | ",
                    "   /|###|\\ | ",
                    "  [ ]###[ ]+ ",
                    "    /   \\    ",
                    "   d     b   "
            };
            case MAGO -> new String[]{
                    "     /^\\     ",
                    "    /___\\  * ",
                    "    (o_o) /  ",
                    "   /|===|/   ",
                    "    |:::|    ",
                    "    /   \\    "
            };
            case ARQUEIRO -> new String[]{
                    "    /---\\    ",
                    "    (o_o) )  ",
                    "   /|===|->) ",
                    "    |   | )  ",
                    "    /   \\    ",
                    "   d     b   "
            };
            case LADINO -> new String[]{
                    "    _____    ",
                    "   /(o_o)\\   ",
                    "  / |===| \\  ",
                    "  v /   \\ v  ",
                    "    |   |    ",
                    "   d     b   "
            };
        };
    }

    private String getCorClasse(TipoClasse classe) {
        return switch (classe) {
            case CAVALEIRO -> Cores.BRANCO + Cores.NEGRITO;
            case MAGO -> Cores.ROXO + Cores.NEGRITO;
            case ARQUEIRO -> Cores.VERDE + Cores.NEGRITO;
            case LADINO -> Cores.AMARELO + Cores.NEGRITO;
        };
    }

    @Override
    public boolean processarEntrada(String acao, View view) {
        switch (acao) {
            case "UP" -> selecionado = (selecionado - 1 + classes.length) % classes.length;
            case "DOWN" -> selecionado = (selecionado + 1) % classes.length;
            case "ENTER" -> {
                TipoClasse escolhida = classes[selecionado];
                Personagem jogador = escolhida.criar(escolhida.getNomeExibicao());
                EstadoExploracao estado = new EstadoExploracao(TipoMapa.VILA.criar(), jogador);

                view.limparTodasCamadas();
                view.definirCamada(0, new MapaCena(estado));     // Camada 0: Mapa
                view.definirCamada(1, new JogadorCena(estado));  // Camada 1: Jogador
                view.definirCamada(2, new HudCena(estado));      // Camada 2: HUD
            }
            case "QUIT" -> {
                view.limparTodasCamadas();
                view.definirCamada(0, new MenuView(false));
            }
        }
        return true;
    }
}
