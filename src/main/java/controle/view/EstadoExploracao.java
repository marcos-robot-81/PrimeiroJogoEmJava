package controle.view;

import Pesonagem.Estatisticas;
import Pesonagem.Personagem;
import enums.TipoInimigo;
import enums.TipoMapa;
import ites.Iten;
import mapa.Mapa;

import java.util.Random;

public class EstadoExploracao {
    private Mapa mapa;
    private final Personagem jogador;
    private int jogadorX;
    private int jogadorY;
    private String aviso = "";
    private final Random random = new Random();

    public EstadoExploracao(Mapa mapaInicial, Personagem jogador) {
        this.mapa = mapaInicial;
        this.jogador = jogador;
        this.jogadorX = mapaInicial.getInicioX();
        this.jogadorY = mapaInicial.getInicioY();
    }

    public Mapa getMapa() {
        return mapa;
    }

    public Personagem getJogador() {
        return jogador;
    }

    public int getJogadorX() {
        return jogadorX;
    }

    public int getJogadorY() {
        return jogadorY;
    }

    public String getAviso() {
        return aviso;
    }

    public void setAviso(String aviso) {
        this.aviso = aviso != null ? aviso : "";
    }

    public void moverJogador(int dx, int dy, View view) {
        int novoX = jogadorX + dx;
        int novoY = jogadorY + dy;
        if (novoX < 0 || novoX >= Mapa.LARGURA || novoY < 0 || novoY >= Mapa.ALTURA) {
            return;
        }

        char tile = mapa.getGrade()[novoY][novoX];

        // Interação com Mercador (V) -> abre LojaCena na Camada 3
        if (tile == 'V') {
            aviso = "Conversando com o Mercador...";
            view.definirCamada(3, new LojaCena(this));
            return;
        }

        // Encontro com Inimigo (L, B, D) -> abre CombateCena na Camada 3
        TipoInimigo tipoInimigo = TipoInimigo.porSimbolo(tile);
        if (tipoInimigo != null) {
            aviso = "Combate contra " + tipoInimigo.getNome() + "!";
            view.definirCamada(3, new CombateCena(this, tipoInimigo.criar(), novoX, novoY));
            return;
        }

        if (!mapa.ehCaminhavel(novoX, novoY)) {
            return;
        }

        jogadorX = novoX;
        jogadorY = novoY;
        aviso = "";

        // Coleta automática de item no chão (?)
        if (tile == '?') {
            Iten item = gerarItemAleatorio();
            jogador.adicionarItem(item);
            mapa.getGrade()[jogadorY][jogadorX] = ' ';
            aviso = "Você pegou do chão: " + item.getNomeIten() + "! (Abra com I)";
        } else if (tile == '$') {
            int ouro = 25 + random.nextInt(26);
            jogador.adicionarDinheiro(ouro);
            mapa.getGrade()[jogadorY][jogadorX] = ' ';
            aviso = "Baú aberto! Você encontrou $" + ouro + " de ouro!";
        } else if (tile == '!') {
            Estatisticas s = jogador.getEstatisticas();
            s.setHp(Math.max(1, s.getHp() - 10));
            mapa.getGrade()[jogadorY][jogadorX] = ' ';
            aviso = "Armadilha! Você perdeu 10 HP!";
        } else if (tile == Mapa.PORTAL_PROXIMO && mapa.getProximoMapa() != null) {
            trocarMapa(mapa.getProximoMapa(), false);
        } else if (tile == Mapa.PORTAL_ANTERIOR && mapa.getMapaAnterior() != null) {
            trocarMapa(mapa.getMapaAnterior(), true);
        }
    }

    private Iten gerarItemAleatorio() {
        int sorteio = random.nextInt(3);
        if (sorteio == 0) {
            Iten p = new Iten("Poção de Vida", "pocao_hp");
            p.setHpBonos(35);
            return p;
        } else if (sorteio == 1) {
            Iten m = new Iten("Poção de Mana", "pocao_mana");
            m.setManaBonos(25);
            return m;
        } else {
            Iten e = new Iten("Adaga Encontrada", "atk");
            e.setAtkBonos(3);
            return e;
        }
    }

    private void trocarMapa(TipoMapa destino, boolean voltando) {
        this.mapa = destino.criar();
        if (voltando) {
            this.jogadorX = this.mapa.getRetornoX();
            this.jogadorY = this.mapa.getRetornoY();
        } else {
            this.jogadorX = this.mapa.getInicioX();
            this.jogadorY = this.mapa.getInicioY();
        }
        this.aviso = "Entrou em: " + this.mapa.getNome();
    }

    public int calcularCamX(int larguraTela) {
        return Math.max(0, Math.min(jogadorX - larguraTela / 2, Mapa.LARGURA - larguraTela));
    }

    public int calcularCamY(int alturaAreaMapa) {
        return Math.max(0, Math.min(jogadorY - alturaAreaMapa / 2, Mapa.ALTURA - alturaAreaMapa));
    }
}
