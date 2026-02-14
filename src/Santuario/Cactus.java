package Santuario;

public class Cactus extends Planta {

    private double cantidadDeEspinas;
    private double capacidadAlmacenamientoAgua;

    public Cactus(double espinas, double agua) {
        super(true);
        this.cantidadDeEspinas = espinas;
        this.capacidadAlmacenamientoAgua = agua;
    }

    public void retraerEspinas() {
        System.out.println("El cactus retrae sus espinas");
    }

    public void desplegarEspinas() {
        System.out.println("El cactus despliega sus espinas");
    }
}
