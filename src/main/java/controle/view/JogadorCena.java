package controle.view;

public class JogadorCena implements Cena {
    private final EstadoExploracao estado;

    public JogadorCena(EstadoExploracao estado) {
        this.estado = estado;
    }

    @Override
    public void renderizar(TelaBuffer buffer) {
        int larguraTela = buffer.getLargura();
        int alturaAreaMapa = Math.max(1, buffer.getAltura() - 2);

        int camX = estado.calcularCamX(larguraTela);
        int camY = estado.calcularCamY(alturaAreaMapa);

        int telaX = estado.getJogadorX() - camX;
        int telaY = (estado.getJogadorY() - camY) + 1; // +1 por causa da barra superior do HUD

        if (telaY >= 1 && telaY < buffer.getAltura() - 1) {
            buffer.escrever(telaX, telaY, '@', Cores.AMARELO + Cores.NEGRITO);
        }
    }

    @Override
    public boolean processarEntrada(String acao, View view) {
        return switch (acao) {
            case "UP" -> {
                estado.moverJogador(0, -1, view);
                yield true;
            }
            case "DOWN" -> {
                estado.moverJogador(0, 1, view);
                yield true;
            }
            case "LEFT" -> {
                estado.moverJogador(-1, 0, view);
                yield true;
            }
            case "RIGHT" -> {
                estado.moverJogador(1, 0, view);
                yield true;
            }
            case "QUIT" -> {
                view.encerrar();
                yield true;
            }
            default -> false;
        };
    }
}
