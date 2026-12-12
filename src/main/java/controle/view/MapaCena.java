package controle.view;

import mapa.Mapa;

public class MapaCena implements Cena {
    private final EstadoExploracao estado;

    public MapaCena(EstadoExploracao estado) {
        this.estado = estado;
    }

    @Override
    public void renderizar(TelaBuffer buffer) {
        int larguraTela = buffer.getLargura();
        int areaMapaAltura = Math.max(1, buffer.getAltura() - 2);

        int camX = estado.calcularCamX(larguraTela);
        int camY = estado.calcularCamY(areaMapaAltura);

        char[][] grade = estado.getMapa().getGrade();
        for (int telaY = 0; telaY < areaMapaAltura; telaY++) {
            int mapaY = camY + telaY;
            if (mapaY < 0 || mapaY >= Mapa.ALTURA) continue;

            for (int telaX = 0; telaX < larguraTela; telaX++) {
                int mapaX = camX + telaX;
                if (mapaX < 0 || mapaX >= Mapa.LARGURA) continue;

                char tile = grade[mapaY][mapaX];
                buffer.escrever(telaX, telaY + 1, tile, corDoTile(tile));
            }
        }
    }

    @Override
    public boolean processarEntrada(String acao, View view) {
        return false;
    }

    private String corDoTile(char tile) {
        return switch (tile) {
            case '#', 'O', '^' -> Cores.BRANCO;
            case 'T' -> Cores.VERDE + Cores.NEGRITO;
            case '.' -> Cores.VERDE;
            case '~' -> Cores.AZUL + Cores.NEGRITO;
            case 'H', '=', '+' -> Cores.AMARELO;
            case '*', '$', '?' -> Cores.AMARELO + Cores.NEGRITO;
            case 'V' -> Cores.ROXO + Cores.NEGRITO;
            case '>', '<' -> Cores.CIANO + Cores.NEGRITO;
            case 'D', 'L', 'B', '!' -> Cores.VERMELHO + Cores.NEGRITO;
            default -> Cores.BRANCO;
        };
    }
}
