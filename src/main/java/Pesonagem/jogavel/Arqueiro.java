package Pesonagem.jogavel;

import Pesonagem.Personagem;
import enums.TipoClasse;

public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome, TipoClasse.ARQUEIRO, 100f, 50f, 17f, 10f, 16f);
    }
}
