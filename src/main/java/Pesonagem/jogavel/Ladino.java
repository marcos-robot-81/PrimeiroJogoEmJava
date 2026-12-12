package Pesonagem.jogavel;

import Pesonagem.Personagem;
import enums.TipoClasse;

public class Ladino extends Personagem {
    public Ladino(String nome) {
        super(nome, TipoClasse.LADINO, 95f, 45f, 18f, 9f, 20f);
    }
}
