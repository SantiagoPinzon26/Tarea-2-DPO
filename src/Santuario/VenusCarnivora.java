package Santuario;

public class VenusCarnivora extends Planta {

    private int insectosAtrapados;

    public VenusCarnivora() {
        super(true);
        this.insectosAtrapados = 0;
    }

    public void cerrarTrampa() {
        insectosAtrapados++;
        System.out.println("La venus atrapó un insecto");
    }

    public void digerirPresa() {
        System.out.println("La venus digiere la presa");
    }
}
