package Pesonagem;

import enums.TipoClasse;

public abstract class Personagem {
    private String nome;
    private final TipoClasse tipoClasse;
    private final Estatisticas estatisticas;
    private int dinheiro;

    protected Personagem(String nome, TipoClasse tipoClasse, float hpMax, float manaMax, float atk, float def, float agilidade) {
        this.nome = nome;
        this.tipoClasse = tipoClasse;
        this.estatisticas = new Estatisticas(hpMax);
        this.estatisticas.setHp(hpMax);
        this.estatisticas.setManaMax(manaMax);
        this.estatisticas.setMana(manaMax);
        this.estatisticas.setAkt(atk);
        this.estatisticas.setDef(def);
        this.estatisticas.setAgilidade(agilidade);
        this.estatisticas.setLeval(1);
        this.estatisticas.setXp(0);
        this.dinheiro = 50;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoClasse getTipoClasse() {
        return tipoClasse;
    }

    public Estatisticas getEstatisticas() {
        return estatisticas;
    }

    public int getDinheiro() {
        return dinheiro;
    }

    public void setDinheiro(int dinheiro) {
        this.dinheiro = Math.max(0, dinheiro);
    }
}
