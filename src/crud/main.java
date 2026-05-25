package crud;


public class main {

    public static void main(String[] args) {
        modelo modelo = new modelo();
        vistaprincipal vista = new vistaprincipal();

        controlador controlador = new controlador(vista, modelo);

        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
}
