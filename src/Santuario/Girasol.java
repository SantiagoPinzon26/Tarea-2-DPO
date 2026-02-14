package Santuario;

public class Girasol extends Planta {

    private double diametroFlor;

    public Girasol(double diametroFlor) {
        super(true);
        this.diametroFlor = diametroFlor;
    }

    public void producirSemillas() {
        System.out.println("El girasol produce semillas");
    }

    public void buscarSol() {
        System.out.println("El girasol busca el sol");
    }
}
