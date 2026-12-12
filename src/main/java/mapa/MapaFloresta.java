package mapa;

import enums.TipoMapa;

public class MapaFloresta extends MapaBase {
    public MapaFloresta() {
        gerar();
    }

    private void gerar() {
        preencher('.');
        borda('#');

        // Árvores densas espalhadas por toda a floresta
        for (int y = 4; y < ALTURA - 4; y += 5) {
            for (int x = 4; x < LARGURA - 4; x += 6) {
                colocar(x, y, 'T');
                if ((x + y) % 2 == 0) {
                    colocar(x + 1, y, 'T');
                    colocar(x, y + 1, 'T');
                }
            }
        }

        // Rio atravessando a floresta de oeste a leste
        retangulo(2, 145, LARGURA - 3, 152, '~');

        // Trilha sinuosa conectando Sul (294) -> Ponte (145..152) -> Clareira -> Norte (4)
        corredorV(98, 220, 294, 5, ' ');
        corredorH(60, 102, 220, 4, ' ');
        corredorV(60, 153, 223, 5, ' ');

        // Ponte de madeira sobre o rio
        retangulo(60, 145, 64, 152, '=');

        // Continuação da trilha ao norte do rio
        corredorV(60, 100, 144, 5, ' ');
        corredorH(60, 135, 100, 4, ' ');
        corredorV(130, 45, 103, 5, ' ');
        corredorH(98, 134, 45, 4, ' ');
        corredorV(98, 4, 48, 5, ' ');

        // Clareira de acampamento com fogueira (*) e baú ($)
        retangulo(115, 85, 145, 115, ' ');
        colocar(130, 100, '*');
        colocar(140, 90, '$');

        // Ladrões e itens caídos pela floresta
        colocar(100, 250, 'L');
        colocar(62, 185, 'L');
        colocar(132, 70, 'L');
        colocar(80, 221, '?');
        colocar(62, 120, '?');

        // Portais de entrada (Sul -> Vila) e saída (Norte -> Castelo)
        colocar(100, 294, PORTAL_ANTERIOR);
        colocar(100, 4, PORTAL_PROXIMO);
    }

    @Override
    public TipoMapa getTipo() {
        return TipoMapa.FLORESTA;
    }

    @Override
    public int getInicioX() {
        return 100;
    }

    @Override
    public int getInicioY() {
        return 291;
    }

    @Override
    public int getRetornoX() {
        return 100;
    }

    @Override
    public int getRetornoY() {
        return 7;
    }

    @Override
    public TipoMapa getProximoMapa() {
        return TipoMapa.CASTELO;
    }

    @Override
    public TipoMapa getMapaAnterior() {
        return TipoMapa.VILA;
    }
}
