package Trabajo.arriendoaustral.dao;

import Trabajo.arriendoaustral.Model.Arriendo;
import java.util.List;

public interface ArriendoDAO {

    void agregarArriendo(Arriendo arriendo);

    List<Arriendo> listarArriendos();

    Arriendo buscarArriendo(String codigoArriendo);

    void actualizarArriendo(Arriendo arriendo);

    void eliminarArriendo(String codigoArriendo);
}