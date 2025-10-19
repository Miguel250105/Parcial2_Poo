/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author migue
 */
public class Profesor extends Persona {
    
    private long cedula;
    private String area;
    private double salarioHora;
    private int horasMes;

    public Profesor(String nombre, String direccion, long telefono, String fechaNacimiento,
                    long cedula, String area, double salarioHora, int horasMes) {
        
        super(nombre, direccion, telefono, fechaNacimiento);
        
        this.cedula = cedula;
        this.area = area;
        this.salarioHora = salarioHora;
        this.horasMes = horasMes;
    }

    public double calcularSalarioMensual() {
        
        double salarioParcial = salarioHora * horasMes;
        double bonoPreparacion = salarioParcial * 0.20;
        return salarioParcial + bonoPreparacion;
    }

    public double calcularPrestaciones() {
        
        return calcularSalarioMensual() * 0.17;
    }

    @Override
    public String mostrarInfo() {
        
        return super.mostrarInfo() + "\n" + "Cédula: " + cedula + "\n" + "Área: " + area + "\n"
                + "Salario mensual: " + calcularSalarioMensual() + "\n" + "Prestaciones: " + calcularPrestaciones();
    }
}
