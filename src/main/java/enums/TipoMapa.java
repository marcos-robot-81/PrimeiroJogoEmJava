package enums;

import mapa.Mapa;
import mapa.MapaCastelo;
import mapa.MapaCaverna;
import mapa.MapaFloresta;
import mapa.MapaMasmorra;
import mapa.MapaVila;

public enum TipoMapa {
    VILA(1, "Fase 1 - Vila de Pedra Alta"),
    FLORESTA(2, "Fase 2 - Floresta Sombria"),
    CASTELO(3, "Fase 3 - Castelo em Ruínas"),
    CAVERNA(4, "Fase 4 - Caverna dos Ecoantes"),
    MASMORRA(5, "Fase 5 - Masmorra do Dragão");

    private final int numero;
    private final String nomeExibicao;

    TipoMapa(int numero, String nomeExibicao) {
        this.numero = numero;
        this.nomeExibicao = nomeExibicao;
    }

    public int getNumero() {
        return numero;
    }

    public String getNomeExibicao() {
        return nomeExibicao;
    }

    public Mapa criar() {
        return switch (this) {
            case VILA -> new MapaVila();
            case FLORESTA -> new MapaFloresta();
            case CASTELO -> new MapaCastelo();
            case CAVERNA -> new MapaCaverna();
            case MASMORRA -> new MapaMasmorra();
        };
    }
}
