/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package centrodeportivo;


import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {


    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;
    
    //Implementa un constructor 
    public Reserva(String codigo, String nombreCliente, Instalacion instalacion, LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
    }
    
    //devuelve el precio de la reserva
    public double calcularPrecio(){
        return instalacion.getPrecioHora() * duracion; 
    }

     public void mostrarInformacionRerserva(){
         System.out.println("El codigo es: "+ codigo +"El nombre del cliente es: " +nombreCliente+"La instalacion es: "+instalacion+"La fecha es: "+fecha+"La hora de inicio es: "+horaInicio+"La duracion es: "+duracion);
    }
     
}