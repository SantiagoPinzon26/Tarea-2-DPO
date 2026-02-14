package Santuario;

import java.util.ArrayList;
import java.util.List;

public class Santuario {

    private List<SerVivo> seres;

    public Santuario() {
        seres = new ArrayList<>();
    }

    public void agregarSerVivo(SerVivo ser) {
        seres.add(ser);
    }

    public List<SerVivo> getSeres() {
        return seres;
    }
}
