package Santuario;

public class Gato extends Mascota {

    private int vidasRestantes;
    private boolean esCazador;

    public Gato(String edad, String nombre, int vidas, boolean cazador) {
        super(edad, nombre);
        this.vidasRestantes = vidas;
        this.esCazador = cazador;
    }

    public void ronronear() {
        System.out.println(nombre + " está ronroneando");
    }
}
