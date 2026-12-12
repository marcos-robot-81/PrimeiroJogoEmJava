package Pesonagem;

import enums.TipoInimigo;

public class Inimigo {
    private final TipoInimigo tipo;
    private final String nome;
    private int hp;
    private final int hpMax;
    private final int atk;
    private final int def;
    private final int recompensaOuro;
    private final int recompensaXp;

    public Inimigo(TipoInimigo tipo, String nome, int hpMax, int atk, int def, int recompensaOuro, int recompensaXp) {
        this.tipo = tipo;
        this.nome = nome;
        this.hpMax = hpMax;
        this.hp = hpMax;
        this.atk = atk;
        this.def = def;
        this.recompensaOuro = recompensaOuro;
        this.recompensaXp = recompensaXp;
    }

    public TipoInimigo getTipo() {
        return tipo;
    }

    public String getNome() {
        return nome;
    }

    public int getHp() {
        return hp;
    }

    public int getHpMax() {
        return hpMax;
    }

    public int getAtk() {
        return atk;
    }

    public int getDef() {
        return def;
    }

    public int getRecompensaOuro() {
        return recompensaOuro;
    }

    public int getRecompensaXp() {
        return recompensaXp;
    }

    public void receberDano(int dano) {
        this.hp = Math.max(0, this.hp - Math.max(1, dano));
    }

    public boolean estaVivo() {
        return hp > 0;
    }
}
