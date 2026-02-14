package Santuario;

public class Perro extends Mascota {

    private int nivelDeEnergia;
    private boolean esLazarillo;

    public Perro(String edad, String nombre, int energia, boolean lazarillo) {
        super(edad, nombre);
        this.nivelDeEnergia = energia;
        this.esLazarillo = lazarillo;
    }

    public void traerObjeto(String objeto) {
        System.out.println(nombre + " trae el objeto: " + objeto);
    }
}
