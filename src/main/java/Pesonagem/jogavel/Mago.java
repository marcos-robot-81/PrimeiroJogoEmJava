package Pesonagem.jogavel;

import Pesonagem.Personagem;
import enums.TipoClasse;

public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome, TipoClasse.MAGO, 85f, 120f, 20f, 8f, 11f);
    }
}
