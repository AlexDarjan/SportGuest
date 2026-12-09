/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package centrodeportivo;

import java.time.LocalDate;

/**
 *
 * @author usumaniana
 */
public class CentroDeportivo {
    
    private LocalDate fechaReserva;
    private int personaReserva;
    
    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public int getPersonaReserva() {
        return personaReserva;
    }

    public void setPersonaReserva(int personaReserva) {
        this.personaReserva = personaReserva;
    }

    public String getInstalacionReservada() {
        return instalacionReservada;
    }

    public void setInstalacionReservada(String instalacionReservada) {
        this.instalacionReservada = instalacionReservada;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(int horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getDuracionReserva() {
        return duracionReserva;
    }

    public void setDuracionReserva(int duracionReserva) {
        this.duracionReserva = duracionReserva;
    }

    public double getPrecioAbonar() {
        return precioAbonar;
    }

    @Override
    public String toString() {
        return "CentroDeportivo{" + "fechaReserva=" + fechaReserva + ", personaReserva=" + personaReserva + ", instalacionReservada=" + instalacionReservada + ", horaInicio=" + horaInicio + ", duracionReserva=" + duracionReserva + ", precioAbonar=" + precioAbonar + '}';
    }


    public void setPrecioAbonar(int precioAbonar) {
        this.precioAbonar = precioAbonar;
    }
    private String instalacionReservada;
    private int horaInicio;
    private int duracionReserva;
    private double precioAbonar;
    
    
    
}
