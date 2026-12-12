package mapa;

import enums.TipoMapa;

public class MapaCaverna extends MapaBase {
    public MapaCaverna() {
        gerar();
    }

    private void gerar() {
        preencher('#');
        borda('#');

        // Câmara de entrada (Sul)
        retangulo(82, 260, 118, 294, ' ');
        colocar(88, 270, '^');
        colocar(112, 275, '^');
        colocar(95, 265, '*');

        // Túnel principal serpentino subindo pela caverna
        corredorV(98, 215, 262, 5, ' ');
        corredorH(40, 102, 215, 5, ' ');

        // Câmara dos Cristais (Oeste)
        retangulo(25, 165, 75, 215, ' ');
        colocar(35, 180, '*');
        colocar(65, 175, '*');
        colocar(45, 200, '^');
        colocar(32, 172, '$');

        // Túnel até o Lago Subterrâneo (Centro)
        corredorH(72, 145, 175, 5, ' ');
        retangulo(115, 120, 175, 178, ' ');
        // Lago subterrâneo com ponte de pedra
        retangulo(125, 142, 165, 152, '~');
        retangulo(142, 142, 147, 152, '=');

        // Túnel norte até a Câmara Profunda
        corredorV(142, 70, 125, 5, ' ');
        corredorH(85, 146, 70, 5, ' ');
        retangulo(70, 20, 130, 72, ' ');
        colocar(82, 35, '^');
        colocar(118, 35, '^');
        colocar(100, 45, '*');

        // Descida para a Masmorra (Norte)
        corredorV(98, 4, 22, 5, ' ');

        // Morcegos gigantes e itens perdidos na caverna
        colocar(100, 240, 'B');
        colocar(50, 190, 'B');
        colocar(144, 162, 'B');
        colocar(100, 52, 'B');
        colocar(60, 195, '?');
        colocar(144, 95, '?');

        colocar(100, 294, PORTAL_ANTERIOR);
        colocar(100, 4, PORTAL_PROXIMO);
    }

    @Override
    public TipoMapa getTipo() {
        return TipoMapa.CAVERNA;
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
        return TipoMapa.MASMORRA;
    }

    @Override
    public TipoMapa getMapaAnterior() {
        return TipoMapa.CASTELO;
    }
}
