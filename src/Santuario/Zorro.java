package Santuario;

public class Zorro extends Animal {

    private String tipoPelaje;

    public Zorro(String edad, String tipoPelaje) {
        super(edad);
        this.tipoPelaje = tipoPelaje;
    }

    public void excavarMadriguera() {
        System.out.println("El zorro excava una madriguera");
    }
}
