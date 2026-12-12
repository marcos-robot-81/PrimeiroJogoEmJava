package controle.view;

public interface Cena {
    void renderizar(TelaBuffer buffer);

    /**
     * Processa uma ação do teclado.
     * @return true se a cena consumiu a ação (bloqueia camadas abaixo),
     *         false para deixar a ação passar para a camada inferior.
     */
    boolean processarEntrada(String acao, View view);
}
