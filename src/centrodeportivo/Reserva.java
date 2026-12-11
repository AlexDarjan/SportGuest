/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package centrodeportivo;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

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
        return "El codigo es: " + codigo + " El nombre del cliente es: " + nombreCliente + " La instalacion es: " + instalacion + " La fecha es: " + fecha + " La hora de inicio es: " + horaInicio + " La duracion es: " + duracion + "horas";
    }

    public Reserva() {

    }

    public LocalTime getHoraFin() {
        return horaInicio.plusHours(duracion);
    }

    // FASE 6: buscar cliente
    public boolean buscarCliente(String texto) {
        return nombreCliente.toLowerCase(Locale.ROOT)
                .contains(texto.toLowerCase(Locale.ROOT));
    }

    // FASE 6: nombre del cliente en mayúsculas
    public String getNombreClienteMayusculas() {
        return nombreCliente.toUpperCase(Locale.ROOT);
    }

    // FASE 6: generar descripción con StringBuilder
    public String generarDescripcion() {

        StringBuilder descripcion = new StringBuilder();

        DateTimeFormatter formatoFecha
                = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        DateTimeFormatter formatoHora
                = DateTimeFormatter.ofPattern("HH:mm");

        descripcion.append("RESERVA ")
                .append(codigo)
                .append("\n");

        descripcion.append("Cliente: ")
                .append(nombreCliente)
                .append("\n");

        descripcion.append("Instalación: ")
                .append(instalacion.getinstalacion())
                .append(" (")
                .append(instalacion.getTipo())
                .append(")")
                .append("\n");

        descripcion.append("Fecha: ")
                .append(fecha.format(formatoFecha))
                .append("\n");

        descripcion.append("Horario: ")
                .append(horaInicio.format(formatoHora))
                .append(" - ")
                .append(getHoraFin().format(formatoHora))
                .append("\n");

        descripcion.append("Precio: ")
                .append(String.format(Locale.US, "%.2f",
                        calcularPrecio()))
                .append(" €");

        return descripcion.toString();
    }

    // Mostrar información de la reserva
    public void mostrarInformacion() {
        System.out.println(generarDescripcion());
    }
}

