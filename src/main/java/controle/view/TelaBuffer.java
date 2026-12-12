package controle.view;

public class TelaBuffer {
    private final int largura;
    private final int altura;
    private final char[][] caracteres;
    private final String[][] cores;

    public TelaBuffer(int largura, int altura) {
        this.largura = Math.max(20, largura);
        this.altura = Math.max(10, altura);
        this.caracteres = new char[this.altura][this.largura];
        this.cores = new String[this.altura][this.largura];
        limpar();
    }

    public int getLargura() {
        return largura;
    }

    public int getAltura() {
        return altura;
    }

    public void limpar() {
        for (int y = 0; y < altura; y++) {
            for (int x = 0; x < largura; x++) {
                caracteres[y][x] = ' ';
                cores[y][x] = Cores.RESET;
            }
        }
    }

    public void escrever(int x, int y, char c, String cor) {
        if (x < 0 || x >= largura || y < 0 || y >= altura) {
            return;
        }
        caracteres[y][x] = c;
        cores[y][x] = (cor != null) ? cor : Cores.RESET;
    }

    public void escreverTexto(int x, int y, String texto, String cor) {
        if (y < 0 || y >= altura || texto == null) {
            return;
        }
        for (int i = 0; i < texto.length(); i++) {
            escrever(x + i, y, texto.charAt(i), cor);
        }
    }

    public void preencherRetangulo(int x, int y, int w, int h, char c, String cor) {
        for (int dy = 0; dy < h; dy++) {
            for (int dx = 0; dx < w; dx++) {
                escrever(x + dx, y + dy, c, cor);
            }
        }
    }

    public void desenharCaixa(int x, int y, int w, int h, String corBorda) {
        if (w < 2 || h < 2) {
            return;
        }
        preencherRetangulo(x, y, w, h, ' ', Cores.RESET);

        escrever(x, y, '╔', corBorda);
        escrever(x + w - 1, y, '╗', corBorda);
        escrever(x, y + h - 1, '╚', corBorda);
        escrever(x + w - 1, y + h - 1, '╝', corBorda);

        for (int dx = 1; dx < w - 1; dx++) {
            escrever(x + dx, y, '═', corBorda);
            escrever(x + dx, y + h - 1, '═', corBorda);
        }
        for (int dy = 1; dy < h - 1; dy++) {
            escrever(x, y + dy, '║', corBorda);
            escrever(x + w - 1, y + dy, '║', corBorda);
        }
    }

    public String renderizarParaString() {
        StringBuilder sb = new StringBuilder(largura * altura * 2);
        sb.append("\u001B[H");

        String corAtual = "";
        for (int y = 0; y < altura; y++) {
            for (int x = 0; x < largura; x++) {
                String corCelula = cores[y][x];
                if (!corCelula.equals(corAtual)) {
                    sb.append(Cores.RESET).append(corCelula);
                    corAtual = corCelula;
                }
                sb.append(caracteres[y][x]);
            }
            if (y < altura - 1) {
                sb.append(Cores.RESET).append("\r\n");
                corAtual = "";
            }
        }
        sb.append(Cores.RESET);
        return sb.toString();
    }
}
