package mapa;

public abstract class MapaBase implements Mapa {
    protected final char[][] grade = new char[ALTURA][LARGURA];

    @Override
    public char[][] getGrade() {
        return grade;
    }

    protected void preencher(char tile) {
        for (int y = 0; y < ALTURA; y++) {
            for (int x = 0; x < LARGURA; x++) {
                grade[y][x] = tile;
            }
        }
    }

    protected void borda(char tile) {
        for (int x = 0; x < LARGURA; x++) {
            grade[0][x] = tile;
            grade[ALTURA - 1][x] = tile;
        }
        for (int y = 0; y < ALTURA; y++) {
            grade[y][0] = tile;
            grade[y][LARGURA - 1] = tile;
        }
    }

    protected void retangulo(int x1, int y1, int x2, int y2, char tile) {
        int minX = Math.max(1, Math.min(x1, x2));
        int maxX = Math.min(LARGURA - 2, Math.max(x1, x2));
        int minY = Math.max(1, Math.min(y1, y2));
        int maxY = Math.min(ALTURA - 2, Math.max(y1, y2));
        for (int y = minY; y <= maxY; y++) {
            for (int x = minX; x <= maxX; x++) {
                grade[y][x] = tile;
            }
        }
    }

    protected void sala(int x, int y, int w, int h, char parede, char chao) {
        retangulo(x, y, x + w - 1, y + h - 1, parede);
        retangulo(x + 1, y + 1, x + w - 2, y + h - 2, chao);
    }

    protected void casa(int x, int y, int w, int h, int portaX, int portaY) {
        sala(x, y, w, h, 'H', ' ');
        colocar(portaX, portaY, '+');
    }

    protected void corredorH(int x1, int x2, int y, int largura, char chao) {
        retangulo(x1, y, x2, y + largura - 1, chao);
    }

    protected void corredorV(int x, int y1, int y2, int largura, char chao) {
        retangulo(x, y1, x + largura - 1, y2, chao);
    }

    protected void colocar(int x, int y, char tile) {
        if (x >= 0 && x < LARGURA && y >= 0 && y < ALTURA) {
            grade[y][x] = tile;
        }
    }

    @Override
    public boolean ehCaminhavel(int x, int y) {
        if (x < 0 || x >= LARGURA || y < 0 || y >= ALTURA) {
            return false;
        }
        char tile = grade[y][x];
        return tile != '#' && tile != 'T' && tile != '~' && tile != 'H' && tile != 'O' && tile != '^';
    }
}
