/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package centrodeportivo;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {

    //Identificador de la reserva.
    private String codigo;
    //Nombre del usuario.
    private String nombreCliente;
    //Instalación reservada.
    private Instalacion instalacion;
    //Día de la reserva.
    private LocalDate fecha;
    //Hora de comienzo.
    private LocalTime horaInicio;
    //Duración en horas.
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Instalacion getInstalacion() {
        return instalacion;
    }

    public void setInstalacion(Instalacion instalacion) {
        this.instalacion = instalacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    


    //devuelve el precio de la reserva
    public double calcularPrecio() {
        return instalacion.getPrecioHora() * duracion;
    }

    public String mostrarInformacionRerserva() {
        return "El codigo es: " + codigo + " El nombre del cliente es: " + nombreCliente + " La instalacion es: " + instalacion + " La fecha es: " + fecha + " La hora de inicio es: " + horaInicio + " La duracion es: " + duracion+"horas";
    }
    public Reserva(){
        
    }
    public LocalTime getHoraFin(){
        return horaInicio.plusHours(duracion);
    }

}
