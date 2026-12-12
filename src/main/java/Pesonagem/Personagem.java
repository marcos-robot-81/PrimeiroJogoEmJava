package Pesonagem;

import enums.TipoClasse;
import ites.Iten;

import java.util.ArrayList;
import java.util.List;

public abstract class Personagem {
    private String nome;
    private final TipoClasse tipoClasse;
    private final Estatisticas estatisticas;
    private int dinheiro;
    private final List<Iten> inventario = new ArrayList<>();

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
        this.dinheiro = 60;

        // Começa com 1 Poção de Vida no inventário
        Iten pocaoInicial = new Iten("Poção de Vida", "pocao_hp");
        pocaoInicial.setHpBonos(35);
        inventario.add(pocaoInicial);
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

    public void adicionarDinheiro(int valor) {
        this.dinheiro = Math.max(0, this.dinheiro + valor);
    }

    public boolean gastarDinheiro(int valor) {
        if (dinheiro < valor) {
            return false;
        }
        dinheiro -= valor;
        return true;
    }

    public List<Iten> getInventario() {
        return inventario;
    }

    public void adicionarItem(Iten item) {
        if (item != null) {
            inventario.add(item);
        }
    }

    public String usarItem(int indice) {
        if (indice < 0 || indice >= inventario.size()) {
            return "Item inválido.";
        }
        Iten item = inventario.get(indice);
        String tipo = item.getTipo() != null ? item.getTipo() : "";

        switch (tipo) {
            case "pocao_hp" -> {
                float novoHp = Math.min(estatisticas.getHpMax(), estatisticas.getHp() + item.getHpBonos());
                estatisticas.setHp(novoHp);
                inventario.remove(indice);
                return "Usou " + item.getNomeIten() + " (+" + (int) item.getHpBonos() + " HP)!";
            }
            case "pocao_mana" -> {
                float novaMana = Math.min(estatisticas.getManaMax(), estatisticas.getMana() + item.getManaBonos());
                estatisticas.setMana(novaMana);
                inventario.remove(indice);
                return "Usou " + item.getNomeIten() + " (+" + (int) item.getManaBonos() + " MP)!";
            }
            case "atk" -> {
                estatisticas.setAkt(estatisticas.getAkt() + item.getAtkBonos());
                inventario.remove(indice);
                return "Equipou " + item.getNomeIten() + " (+" + (int) item.getAtkBonos() + " ATK)!";
            }
            case "def" -> {
                estatisticas.setDef(estatisticas.getDef() + item.getDefBonos());
                inventario.remove(indice);
                return "Equipou " + item.getNomeIten() + " (+" + (int) item.getDefBonos() + " DEF)!";
            }
            default -> {
                return "Não foi possível usar " + item.getNomeIten() + ".";
            }
        }
    }

    public boolean usarPrimeiraPocaoVida() {
        for (int i = 0; i < inventario.size(); i++) {
            if ("pocao_hp".equals(inventario.get(i).getTipo())) {
                usarItem(i);
                return true;
            }
        }
        return false;
    }

    public void ganharXp(int xpGanho) {
        float novoXp = estatisticas.getXp() + xpGanho;
        while (novoXp >= 100) {
            novoXp -= 100;
            estatisticas.setLeval(estatisticas.getLeval() + 1);
            estatisticas.setHpMax(estatisticas.getHpMax() + 15);
            estatisticas.setHp(estatisticas.getHpMax());
            estatisticas.setManaMax(estatisticas.getManaMax() + 10);
            estatisticas.setMana(estatisticas.getManaMax());
            estatisticas.setAkt(estatisticas.getAkt() + 3);
            estatisticas.setDef(estatisticas.getDef() + 2);
        }
        estatisticas.setXp(novoXp);
    }
}
