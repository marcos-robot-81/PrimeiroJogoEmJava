package controle.view;

public class MenuView implements Cena {
    private final boolean modoSobreposicao;
    private final String[] opcoes;
    private int selecionado = 0;
    private String mensagem = "";

    public MenuView() {
        this(false);
    }

    public MenuView(boolean modoSobreposicao) {
        this.modoSobreposicao = modoSobreposicao;
        if (modoSobreposicao) {
            this.opcoes = new String[]{
                    "Voltar ao Mapa",
                    "Ver Itens",
                    "Menu Principal",
                    "Sair do Jogo"
            };
        } else {
            this.opcoes = new String[]{
                    "Novo Jogo (Escolher Classe)",
                    "Ver Itens",
                    "Sair"
            };
        }
    }

    @Override
    public void renderizar(TelaBuffer buffer) {
        int larguraTela = buffer.getLargura();
        int alturaTela = buffer.getAltura();

        if (!modoSobreposicao) {
            desenharDragaoFundo(buffer);
        }

        int larguraCaixa = Math.min(Math.max(42, larguraTela - 10), 54);
        int alturaCaixa = 7 + opcoes.length + (mensagem.isEmpty() ? 0 : 2);

        int x = Math.max(0, (larguraTela - larguraCaixa) / 2);
        int yCentral = Math.max(0, (alturaTela - alturaCaixa) / 2);
        int y = modoSobreposicao
                ? yCentral
                : Math.min(Math.max(0, alturaTela - alturaCaixa - 2), yCentral + 5);
        int larguraInterna = larguraCaixa - 2;

        buffer.desenharCaixa(x, y, larguraCaixa, alturaCaixa, Cores.AMARELO + Cores.NEGRITO);

        String titulo = modoSobreposicao ? "MENU (PAUSA)" : "DERROTE O DRAGÃO";
        int tituloX = x + 1 + Math.max(0, (larguraInterna - titulo.length()) / 2);
        buffer.escreverTexto(tituloX, y + 1, titulo, Cores.VERMELHO + Cores.NEGRITO);

        for (int dx = 1; dx < larguraCaixa - 1; dx++) {
            buffer.escrever(x + dx, y + 2, '─', Cores.AMARELO);
        }

        for (int i = 0; i < opcoes.length; i++) {
            boolean ativo = (i == selecionado);
            String texto = (ativo ? " ▶ " : "   ") + opcoes[i];
            String cor = ativo ? (Cores.VERDE + Cores.NEGRITO) : Cores.BRANCO;
            buffer.escreverTexto(x + 2, y + 4 + i, texto, cor);
        }

        if (!mensagem.isEmpty()) {
            buffer.escreverTexto(x + 2, y + 5 + opcoes.length, mensagem, Cores.CIANO);
        }

        String dica = "↑/↓: Navegar • Enter: Selecionar • Q: Sair";
        int dicaX = x + Math.max(0, (larguraCaixa - dica.length()) / 2);
        buffer.escreverTexto(dicaX, y + alturaCaixa, dica, Cores.CIANO);
    }

    private void desenharDragaoFundo(TelaBuffer buffer) {
        String[] dragao = {
                "                                                 /===-_---~~~~~~~~~------____  ",
                "                                                |===-~___                _,-'  ",
                "                 -==\\\\                         `//~\\\\   ~~~~`---.___.-~~      ",
                "             ______-==|                         | |  \\\\           _-~`        ",
                "       __--~~~  ,-/-==\\\\                        | |   `\\        ,'            ",
                "    _-~       /'    |  \\\\                      / /      \\      /              ",
                "  .'        /       |   \\\\                   /' /        \\   /'               ",
                " /  ____  /         |    \\`\\.__/-~~ ~ \\ _ _/'  /          \\/'                 ",
                "/-'~    ~~~~~---__  |     ~-/~         ( )   /'        _--~`                  ",
                "                  \\_|      /        _)   ;  ),   __--~~                       ",
                "                    '~~--_/      _-~/-  / \\   '-~ \\                           ",
                "                   {\\__--_/}    / \\\\_>- )<__\\      \\                          ",
                "                   /'   (_/  _-~  | |__>--<__|      |                         ",
                "                  |0  0 _/) )-~     | |__>--<__|      |                       ",
                "                  / /~ ,_/       / /__>---<__/      |                         ",
                "                 o o _//        /-~_>---<__-~      /                          ",
                "                 (^(~          /~_>---<__-      _-~                           ",
                "                ,/|           /__>--<__/     _-~                              ",
                "             ,//('(          |__>--<__|     /                  .----_         ",
                "            ( ( '))          |__>--<__|    |                 /' _---_~\\       ",
                "         `-)) )) (           |__>--<__|    |               /'  /     ~\\`\\     ",
                "        ,/,'//( (             \\__>--<__\\    \\            /'  //        ||     ",
                "      ,( ( ((, ))              ~-__>--<_~-_  ~--____---~' _/'/        /'      ",
                "    `~/  )` ) ,/|                 ~-_~>--<_/-__       __-~ _/                 ",
                "  ._-~//( )/ )) `                    ~~-'_/_/ /~~~~~~~__--~                   ",
                "   ;'( ')/ ,)(                              ~~~~~~~~~~                        ",
                "  ' ') '( (/                                                                  "
        };

        int larguraArte = dragao[0].length();
        int alturaArte = dragao.length;
        int inicioX = (buffer.getLargura() - larguraArte) / 2;
        int inicioY = Math.max(0, (buffer.getAltura() - alturaArte) / 2 - 5);

        for (int i = 0; i < alturaArte; i++) {
            String linha = dragao[i];
            for (int j = 0; j < linha.length(); j++) {
                char c = linha.charAt(j);
                if (c != ' ') {
                    String cor = (c == '0' || c == 'o' || c == '~') ? Cores.AMARELO : Cores.VERMELHO;
                    buffer.escrever(inicioX + j, inicioY + i, c, cor);
                }
            }
        }
    }

    @Override
    public boolean processarEntrada(String acao, View view) {
        switch (acao) {
            case "UP" -> {
                selecionado = (selecionado - 1 + opcoes.length) % opcoes.length;
                mensagem = "";
            }
            case "DOWN" -> {
                selecionado = (selecionado + 1) % opcoes.length;
                mensagem = "";
            }
            case "ENTER" -> executarOpcao(view);
            case "MENU", "QUIT" -> {
                if (modoSobreposicao) {
                    view.limparCamada(3);
                } else {
                    view.encerrar();
                }
            }
        }
        return true;
    }

    private void executarOpcao(View view) {
        if (modoSobreposicao) {
            switch (selecionado) {
                case 0 -> view.limparCamada(3);
                case 1 -> mensagem = "[Em breve] Inventário!";
                case 2 -> {
                    view.limparTodasCamadas();
                    view.definirCamada(0, new MenuView(false));
                }
                case 3 -> view.encerrar();
            }
        } else {
            switch (selecionado) {
                case 0 -> {
                    view.limparTodasCamadas();
                    view.definirCamada(0, new SelecaoClasseCena());
                }
                case 1 -> mensagem = "[Em breve] Banco de Itens!";
                case 2 -> view.encerrar();
            }
        }
    }
}
