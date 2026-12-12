package controle.view;

import Pesonagem.Personagem;
import enums.TipoMapa;
import mapa.Mapa;

public class EstadoExploracao {
    private Mapa mapa;
    private final Personagem jogador;
    private int jogadorX;
    private int jogadorY;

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

    public void moverJogador(int dx, int dy) {
        int novoX = jogadorX + dx;
        int novoY = jogadorY + dy;
        if (!mapa.ehCaminhavel(novoX, novoY)) {
            return;
        }

        jogadorX = novoX;
        jogadorY = novoY;

        char tile = mapa.getGrade()[jogadorY][jogadorX];
        if (tile == Mapa.PORTAL_PROXIMO && mapa.getProximoMapa() != null) {
            trocarMapa(mapa.getProximoMapa(), false);
        } else if (tile == Mapa.PORTAL_ANTERIOR && mapa.getMapaAnterior() != null) {
            trocarMapa(mapa.getMapaAnterior(), true);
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
    }

    public int calcularCamX(int larguraTela) {
        return Math.max(0, Math.min(jogadorX - larguraTela / 2, Mapa.LARGURA - larguraTela));
    }

    public int calcularCamY(int alturaAreaMapa) {
        return Math.max(0, Math.min(jogadorY - alturaAreaMapa / 2, Mapa.ALTURA - alturaAreaMapa));
    }
}
