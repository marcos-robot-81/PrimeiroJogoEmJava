package mapa;

import enums.TipoMapa;

public class MapaMasmorra extends MapaBase {
    public MapaMasmorra() {
        gerar();
    }

    private void gerar() {
        preencher('#');
        borda('#');

        // Sala 1: Antecâmara de Entrada (Sul)
        sala(80, 260, 40, 35, '#', ' ');
        colocar(86, 268, '*');
        colocar(113, 268, '*');

        // Corredor das Armadilhas (!)
        corredorV(98, 210, 262, 5, ' ');
        colocar(99, 245, '!');
        colocar(101, 232, '!');
        colocar(100, 220, '!');

        // Sala 2: Salão das Celas (estilo D&D)
        sala(65, 165, 70, 48, '#', ' ');
        // Celas à esquerda e à direita
        sala(25, 170, 38, 16, '#', ' ');
        corredorH(60, 68, 177, 3, '+');
        colocar(32, 176, '$');

        sala(25, 192, 38, 16, '#', ' ');
        corredorH(60, 68, 199, 3, '+');

        sala(137, 170, 38, 16, '#', ' ');
        corredorH(132, 140, 177, 3, '+');

        sala(137, 192, 38, 16, '#', ' ');
        corredorH(132, 140, 199, 3, '+');
        colocar(165, 199, '$');

        // Corredor para a Sala do Tesouro (Oeste) e Sala de Ritual (Leste)
        corredorV(98, 120, 168, 5, ' ');
        corredorH(40, 160, 128, 4, ' ');

        sala(20, 108, 35, 35, '#', ' '); // Câmara do Tesouro
        colocar(30, 118, '$');
        colocar(40, 118, '$');
        colocar(35, 125, '!');

        sala(145, 108, 35, 35, '#', ' '); // Câmara de Ritual
        colocar(162, 125, '*');
        colocar(155, 118, 'O');
        colocar(169, 118, 'O');

        // Corredor Final até o Covil do Dragão (Norte)
        corredorV(98, 72, 130, 5, ' ');
        colocar(100, 105, '!');
        colocar(99, 90, '*');
        colocar(101, 90, '*');

        // Sala 5: Covil do Dragão Ancião (Boss Final)
        sala(55, 12, 90, 62, '#', ' ');
        // Pilares e tochas ao redor da arena do Dragão
        colocar(70, 25, 'O');
        colocar(130, 25, 'O');
        colocar(70, 55, 'O');
        colocar(130, 55, 'O');
        colocar(80, 22, '*');
        colocar(120, 22, '*');
        colocar(80, 58, '*');
        colocar(120, 58, '*');

        // O Dragão e seu tesouro!
        colocar(100, 32, 'D');
        colocar(95, 20, '$');
        colocar(100, 19, '$');
        colocar(105, 20, '$');

        // Guardas da masmorra (Morcegos e Ladrões) e itens no chão
        colocar(100, 185, 'B');
        colocar(85, 185, 'L');
        colocar(115, 185, 'B');
        colocar(100, 145, 'L');
        colocar(90, 275, '?');

        // Saída de retorno para a Caverna (Sul)
        colocar(100, 293, PORTAL_ANTERIOR);
    }

    @Override
    public TipoMapa getTipo() {
        return TipoMapa.MASMORRA;
    }

    @Override
    public int getInicioX() {
        return 100;
    }

    @Override
    public int getInicioY() {
        return 290;
    }

    @Override
    public int getRetornoX() {
        return 100;
    }

    @Override
    public int getRetornoY() {
        return 290;
    }

    @Override
    public TipoMapa getProximoMapa() {
        return null;
    }

    @Override
    public TipoMapa getMapaAnterior() {
        return TipoMapa.CAVERNA;
    }
}
