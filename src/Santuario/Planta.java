package Santuario;

public abstract class Planta implements SerVivo {

    protected boolean tieneClorofila;

    public Planta(boolean tieneClorofila) {
        this.tieneClorofila = tieneClorofila;
    }

    public void hacerFotosintesis() {
        System.out.println("La planta hace fotosíntesis");
    }

    public void esparcirSemillas() {
        System.out.println("La planta esparce semillas");
    }

    
    public void respirar() {
        System.out.println("La planta respira");
    }

    
    public void comer() {
        System.out.println("La planta se nutre");
    }

    
    public void reproducirse() {
        System.out.println("La planta se reproduce");
    }
}
