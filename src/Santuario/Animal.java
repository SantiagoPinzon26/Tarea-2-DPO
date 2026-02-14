package Santuario;

public abstract class Animal implements SerVivo {

    protected String edad;

    public Animal(String edad) {
        this.edad = edad;
    }

    public void hacerSonido() {
        System.out.println("El animal hace un sonido");
    }

    @Override
    public void respirar() {
        System.out.println("El animal respira");
    }

    @Override
    public void comer() {
        System.out.println("El animal come");
    }

    @Override
    public void reproducirse() {
        System.out.println("El animal se reproduce");
    }
}
