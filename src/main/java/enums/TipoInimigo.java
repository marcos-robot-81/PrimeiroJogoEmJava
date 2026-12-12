package enums;

import Pesonagem.Inimigo;

public enum TipoInimigo {
    LADRAO("Ladrão das Sombras", 'L', 55, 13, 5, 25, 35),
    MORCEGO("Morcego Gigante", 'B', 40, 11, 3, 18, 25),
    DRAGAO("Dragão Ancião", 'D', 220, 26, 12, 200, 150);

    private final String nome;
    private final char simbolo;
    private final int hpMax;
    private final int atk;
    private final int def;
    private final int recompensaOuro;
    private final int recompensaXp;

    TipoInimigo(String nome, char simbolo, int hpMax, int atk, int def, int recompensaOuro, int recompensaXp) {
        this.nome = nome;
        this.simbolo = simbolo;
        this.hpMax = hpMax;
        this.atk = atk;
        this.def = def;
        this.recompensaOuro = recompensaOuro;
        this.recompensaXp = recompensaXp;
    }

    public String getNome() {
        return nome;
    }

    public char getSimbolo() {
        return simbolo;
    }

    public Inimigo criar() {
        return new Inimigo(this, nome, hpMax, atk, def, recompensaOuro, recompensaXp);
    }

    public static TipoInimigo porSimbolo(char c) {
        for (TipoInimigo t : values()) {
            if (t.simbolo == c) {
                return t;
            }
        }
        return null;
    }
}
