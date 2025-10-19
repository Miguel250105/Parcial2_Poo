/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Vista;

import javax.swing.JOptionPane;
import Modelo.*;
/**
 *
 * @author migue
 */
public class Parcial2Poo {

    public static void main(String[] args) {

        Colegio colegio = new Colegio(4, 4);

        Profesor profesor1 = new Profesor("Alex Flores", "Calle 105", 3225879654L, "1980-05-20",1269874, "Filosofia", 50000, 38);
        Profesor profesor2 = new Profesor("Alicia Ruiz", "Cra 8", 3206559875L, "1982-10-11", 6624782, "Ingles", 35000, 32);

        Estudiante estudiante1 = new Estudiante("Cristian Palacios", "Calle 44", 3118987743L, "2006-01-18", "2247", 3.8, 4.1);
        Estudiante estudiante2 = new Estudiante("Ana Grisales", "Cra 5", 3114475568L, "2005-08-22", "2345", 4.5, 4.2);

        colegio.agregarProfesor(profesor1);
        colegio.agregarProfesor(profesor2);

        colegio.agregarEstudiante(estudiante1);
        
        estudiante2.calcularNotaDefinitiva(0.60, 0.40);
        colegio.agregarEstudiante(estudiante2);
        
        
        colegio.listarEstudiantes();
        colegio.listarProfesores();   
        
      
    }
}
