/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package centrodeportivo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Month;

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
         c1.cambiarDisponibilidad(true);
         System.out.println(c1.mostrarInformacion());
         System.out.println("El precio por las horas estimadas es: "+c1.calcularPrecio(3));
         //Primera reserva
         Reserva i1 = new Reserva();
         i1.setCodigo("541B2");
         i1.setNombreCliente("Luis");
         i1.setInstalacion(c1);
         i1.setFecha(LocalDate.of(2026, Month.DECEMBER, 15));
         i1.setHoraInicio(LocalTime.of(16, 0));
         i1.setDuracion(3);
         System.out.println("En la reserva: "+i1.mostrarInformacionRerserva());
         
         
         Instalacion c2 = new Instalacion();
         c2.setDisponible(true);
         c2.setTipo("Padel");
         c2.setInstalaciones("Padel");
         c2.setPrecioHora(10);
         System.out.println(c2.mostrarInformacion());
         System.out.println("El precio por las horas estimadas es: "+c2.calcularPrecio(3));
         //Segunda Reserva
         Reserva i2 = new Reserva();
         i2.setCodigo("123Y2");
         i2.setNombreCliente("Alex");
         i2.setInstalacion(c2);
         i2.setFecha(LocalDate.of(2026, Month.DECEMBER, 19));
         i2.setHoraInicio(LocalTime.of(18, 30));
         i2.setDuracion(1);
         System.out.println("En la reserva: "+ i2.mostrarInformacionRerserva());
         
         
         Instalacion c3 = new Instalacion();
         c3.setDisponible(true);
         c3.setTipo("Tenis");
         c3.setInstalaciones("Tenis");
         c3.setPrecioHora(4);
         System.out.println(c3.mostrarInformacion());
         System.out.println("El precio por las horas estimadas es: "+c3.calcularPrecio(3));
         //Tercera Reserva
         Reserva i3 = new Reserva();
         i3.setCodigo("321A2");
         i3.setNombreCliente("Ian");
         i3.setInstalacion(c3);
         i3.setFecha(LocalDate.of(2026, Month.DECEMBER, 20));
         i3.setHoraInicio(LocalTime.of(17, 30));
         i3.setDuracion(2);
         System.out.println("En la reserva: "+i3.mostrarInformacionRerserva());
         
         
         
    }
}
