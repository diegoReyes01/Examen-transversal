package Trabajo.arriendoaustral.Model;

import java.util.ArrayList;

public class GestionArriendos {
    private ArrayList<Arriendo> arriendos;

    public GestionArriendos(){
        arriendos = new ArrayList<>();
    }
    // Implementamos el metodo agregar arriendo
    public void agregarArriendo(Arriendo arriendo) {
        arriendos.add(arriendo);
    }

    // Implementamos el metodo listar arriendos
    public ArrayList<Arriendo> listarArriendos() {
        return new ArrayList<>(arriendos);
    }

    // Implementamos el metodo buscar arriendo
    public Arriendo buscarArriendo(String codigoArriendo) {

        for (Arriendo arriendo : arriendos) {
            // Aparece en rojo porque falta crear el getter y setter una vez creado desaparece el error
            if (arriendo.getCodigoArriendo().equals(codigoArriendo)) {
                return arriendo;
            }
        }
        return null;
    }
}
