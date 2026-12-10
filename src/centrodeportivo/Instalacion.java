/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package centrodeportivo;

/**
 *
 * @author usumaniana
 */

public class Instalacion {  
    private static final double IVA = 0.21;

    public static int numeroInstalaciones = 0;
    
    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }
    
    private String instalaciones;
    private String tipo;
    private double precioHora;
    private boolean disponible;

    public String getInstalaciones() {
        return instalaciones;
    }

    public void setInstalaciones(String instalaciones) {
        this.instalaciones = instalaciones;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(double precioHora) {
        this.precioHora = precioHora;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String mostrarInformacion() {
        return "Instalacion{ " + "instalacion = " + instalaciones + ", tipo = " + tipo + ", precioHora = " + precioHora + ", disponible = " + disponible;
    }

    public double calcularPrecio(int horas) {

        double precio = precioHora * horas;
        return precio ;
    }

    public boolean cambiarDisponibilidad(boolean disponible) {
        if (disponible = true) {
            return false;
        } else {
            return true;
        }
        
        
        
    }
    
    
   
}
