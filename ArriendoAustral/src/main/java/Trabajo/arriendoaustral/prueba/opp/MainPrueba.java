package Trabajo.arriendoaustral.prueba.opp;

import Trabajo.arriendoaustral.Model.ArriendoAuto;
import Trabajo.arriendoaustral.Model.ArriendoCamioneta;
import Trabajo.arriendoaustral.Model.Cliente;

public class MainPrueba {
    public static void main(String[] args){
        Cliente cliente= new Cliente("CLI-0001","Diego");
        ArriendoAuto auto = new ArriendoAuto("ARR-0001",
                "ABCD12",
                cliente,
                3,
                30000,
                "Reservado",
                4,
                "Automatica");
        ArriendoCamioneta camioneta = new ArriendoCamioneta(                "ARR-0002",
                "EFGH34",
                cliente,
                3,
                30000,
                "Reservado",
                "Doble",
                1000
        );
        System.out.println("Total Auto : $" + auto.calcularTotal());
        System.out.println("Total Camioneta : $"+ camioneta.calcularTotal());
        System.out.println("Total Auto: $" + auto.calcularTotal());
        System.out.println("Total Camioneta: $" + camioneta.calcularTotal());
    }
}
