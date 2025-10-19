/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author migue
 */
public class Estudiante extends Persona {
 
    private String codigo;
    private double nota1;
    private double nota2;

    public Estudiante(String nombre, String direccion, long telefono, String fechaNacimiento,
                      String codigo, double nota1, double nota2) {
        
        super(nombre, direccion, telefono, fechaNacimiento);
        
        this.codigo = codigo;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularNotaDefinitiva() {
        
        return (nota1 + nota2) / 2;
    }

    public double calcularNotaDefinitiva(double valorNota1, double valorNota2) {
        
        double nuevaNota = (nota1 * valorNota1 + nota2 * valorNota2) / (valorNota1 + valorNota2);
     
        this.nota1 = nuevaNota;
        this.nota2 = nuevaNota;
        return nuevaNota;
    }

    @Override
    public String mostrarInfo() {
        
        return super.mostrarInfo() + "\n" + "Código: " + codigo + "\n" + "Nota definitiva: " + calcularNotaDefinitiva();
    }
}
