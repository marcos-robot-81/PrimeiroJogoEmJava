package enums;

import Pesonagem.Personagem;
import Pesonagem.jogavel.Arqueiro;
import Pesonagem.jogavel.Cavaleiro;
import Pesonagem.jogavel.Ladino;
import Pesonagem.jogavel.Mago;

public enum TipoClasse {
    CAVALEIRO("Cavaleiro", "Alta defesa e vida, especialista em combate corpo a corpo."),
    MAGO("Mago", "Grande reserva de mana e alto poder arcano."),
    ARQUEIRO("Arqueiro", "Alta agilidade e ataques precisos à distância."),
    LADINO("Ladino", "Muito ágil, foco em esquiva e ataques rápidos.");

    private final String nomeExibicao;
    private final String descricao;

    TipoClasse(String nomeExibicao, String descricao) {
        this.nomeExibicao = nomeExibicao;
        this.descricao = descricao;
    }

    public String getNomeExibicao() {
        return nomeExibicao;
    }

    public String getDescricao() {
        return descricao;
    }

    public Personagem criar(String nome) {
        return switch (this) {
            case CAVALEIRO -> new Cavaleiro(nome);
            case MAGO -> new Mago(nome);
            case ARQUEIRO -> new Arqueiro(nome);
            case LADINO -> new Ladino(nome);
        };
    }
}
