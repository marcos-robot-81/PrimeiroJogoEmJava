package Pesonagem.jogavel;

import Pesonagem.Personagem;
import enums.TipoClasse;

public class Cavaleiro extends Personagem {
    public Cavaleiro(String nome) {
        super(nome, TipoClasse.CAVALEIRO, 140f, 30f, 16f, 18f, 8f);
    }
}
