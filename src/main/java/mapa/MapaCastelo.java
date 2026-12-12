package mapa;

import enums.TipoMapa;

public class MapaCastelo extends MapaBase {
    public MapaCastelo() {
        gerar();
    }

    private void gerar() {
        preencher('#');
        borda('#');

        // Pátio externo do castelo (Sul)
        retangulo(40, 220, 160, 294, '.');
        corredorV(98, 210, 294, 5, ' ');

        // Fosso ao redor da muralha interna com ponte levadiça
        retangulo(35, 210, 165, 215, '~');
        retangulo(97, 210, 103, 215, '=');

        // Grande Salão Principal
        sala(50, 110, 100, 95, '#', ' ');
        corredorV(98, 200, 212, 5, ' '); // Entrada do salão

        // Pilares (O) e tochas (*) no Grande Salão
        for (int y = 125; y <= 190; y += 15) {
            colocar(75, y, 'O');
            colocar(125, y, 'O');
            colocar(82, y, '*');
            colocar(118, y, '*');
        }

        // Alas laterais (Biblioteca a Oeste, Arsenal a Leste)
        sala(15, 135, 32, 45, '#', ' ');
        corredorH(44, 53, 155, 4, ' ');
        colocar(22, 145, '$');

        sala(153, 135, 32, 45, '#', ' ');
        corredorH(147, 156, 155, 4, ' ');
        colocar(175, 145, '$');

        // Sala do Trono ao Norte
        sala(65, 25, 70, 70, '#', ' ');
        corredorV(98, 92, 112, 5, ' ');
        colocar(100, 40, '*');

        // Passagem secreta atrás do trono para a Caverna
        corredorV(99, 4, 27, 3, ' ');

        // Mercador viajante no pátio, Ladrões e itens no castelo
        colocar(106, 250, 'V');
        colocar(100, 175, 'L');
        colocar(100, 130, 'L');
        colocar(100, 60, 'L');
        colocar(90, 155, '?');

        colocar(100, 294, PORTAL_ANTERIOR);
        colocar(100, 4, PORTAL_PROXIMO);
    }

    @Override
    public TipoMapa getTipo() {
        return TipoMapa.CASTELO;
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
        return TipoMapa.CAVERNA;
    }

    @Override
    public TipoMapa getMapaAnterior() {
        return TipoMapa.FLORESTA;
    }
}
