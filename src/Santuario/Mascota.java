package Santuario;

public abstract class Mascota extends Animal {

    protected String nombre;

    public Mascota(String edad, String nombre) {
        super(edad);
        this.nombre = nombre;
    }
}
