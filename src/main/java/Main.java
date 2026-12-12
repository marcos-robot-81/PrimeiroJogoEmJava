import controle.view.MenuView;
import controle.view.View;

public class Main {
    public static void main(String[] args) {
        View view = new View();
        view.iniciar(new MenuView());
    }
}
