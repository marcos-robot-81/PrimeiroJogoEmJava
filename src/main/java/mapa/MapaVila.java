package mapa;

import enums.TipoMapa;

public class MapaVila extends MapaBase {
    public MapaVila() {
        gerar();
    }

    private void gerar() {
        preencher('.');
        borda('#');

        // Estrada principal de paralelepípedos do Sul (285) até o Portão Norte (6)
        corredorV(98, 6, 285, 5, ' ');

        // Praça central da vila
        retangulo(75, 220, 125, 255, ' ');
        // Fonte no meio da praça
        retangulo(96, 234, 104, 240, '~');
        colocar(100, 237, '*');

        // NPC Mercador na praça da vila (logo acima do início) e item no chão para testar
        colocar(104, 246, 'V');
        colocar(95, 248, '?');
        colocar(100, 180, '?');

        // Casas da vila (oeste e leste da praça)
        casa(55, 222, 16, 10, 70, 227); // Estalagem
        casa(55, 238, 16, 10, 70, 243); // Ferraria
        casa(130, 222, 16, 10, 130, 227); // Loja de Poções
        casa(130, 238, 16, 10, 130, 243); // Guilda dos Aventureiros

        // Casas ao longo da estrada norte
        casa(75, 160, 18, 10, 92, 165);
        casa(108, 130, 18, 10, 108, 135);
        casa(75, 90, 18, 10, 92, 95);

        // Pomares e árvores decorativas
        for (int y = 20; y < 280; y += 14) {
            for (int x = 15; x < 185; x += 18) {
                if (Math.abs(x - 100) > 30) {
                    colocar(x, y, 'T');
                    colocar(x + 1, y, 'T');
                    colocar(x, y + 1, 'T');
                }
            }
        }

        // Portão Norte para a Fase 2 (Floresta)
        retangulo(95, 3, 105, 5, '#');
        corredorV(99, 3, 6, 3, ' ');
        colocar(100, 4, PORTAL_PROXIMO);
    }

    @Override
    public TipoMapa getTipo() {
        return TipoMapa.VILA;
    }

    @Override
    public int getInicioX() {
        return 100;
    }

    @Override
    public int getInicioY() {
        return 250;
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
        return TipoMapa.FLORESTA;
    }

    @Override
    public TipoMapa getMapaAnterior() {
        return null;
    }
}
