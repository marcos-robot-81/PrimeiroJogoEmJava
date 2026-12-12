package mapa;

import enums.TipoMapa;

public interface Mapa {
    int LARGURA = 200;
    int ALTURA = 300;

    char PORTAL_PROXIMO = '>';
    char PORTAL_ANTERIOR = '<';

    TipoMapa getTipo();

    default String getNome() {
        return getTipo().getNomeExibicao();
    }

    char[][] getGrade();

    boolean ehCaminhavel(int x, int y);

    int getInicioX();

    int getInicioY();

    int getRetornoX();

    int getRetornoY();

    TipoMapa getProximoMapa();

    TipoMapa getMapaAnterior();
}
