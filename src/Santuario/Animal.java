package Santuario;

public abstract class Animal implements SerVivo {

    protected String edad;

    public Animal(String edad) {
        this.edad = edad;
    }

    public void hacerSonido() {
        System.out.println("El animal hace un sonido");
    }

    
    public void respirar() {
        System.out.println("El animal respira");
    }

    
    public void comer() {
        System.out.println("El animal come");
    }

    
    public void reproducirse() {
        System.out.println("El animal se reproduce");
    }
}
