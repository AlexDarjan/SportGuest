/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package centrodeportivo;

/**
 *
 * @author usumaniana
 */
public class AppCentroDeportivo {
    public static void main(String[]args){
         Instalacion c1 = new Instalacion();
         c1.setDisponible(true);
         c1.setTipo("Futbol");
         c1.setInstalaciones("Futbol");
         c1.setPrecioHora(5);
         System.out.println(c1);
         c1.cambiarDisponibilidad(true);
         
         Instalacion c2 = new Instalacion();
         c2.setDisponible(true);
         c2.setTipo("Padel");
         c2.setInstalaciones("Padel");
         c2.setPrecioHora(10);
         System.out.println(c2);
         
         Instalacion c3 = new Instalacion();
         c3.setDisponible(true);
         c3.setTipo("Tenis");
         c3.setInstalaciones("Tenis");
         c3.setPrecioHora(4);
         System.out.println(c3);
         
         
         
    }
}
