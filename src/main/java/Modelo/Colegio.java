/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import javax.swing.JOptionPane;
/**
 *
 * @author migue
 */
public class Colegio {

    private Profesor[] profesores;
    private Estudiante[] estudiantes;
    private int numProfesores;
    private int numEstudiantes;

    public Colegio(int dimensionProfesor, int dimensionEstudiante) {
        
        profesores = new Profesor[dimensionProfesor];
        estudiantes = new Estudiante[dimensionEstudiante];
        numProfesores = 0;
        numEstudiantes = 0;
    }

    public void agregarProfesor(Profesor p) {
        
        if (numProfesores < profesores.length) {
            profesores[numProfesores] = p;
            numProfesores++;
        }
    }

    public void agregarEstudiante(Estudiante e) {
        
        if (numEstudiantes < estudiantes.length) {
            estudiantes[numEstudiantes] = e;
            numEstudiantes++;
        }
    }

    public void ordenarProfesoresPorSalario() {
        
        for (int i = 0; i < numProfesores - 1; i++) {
            for (int j = 0; j < numProfesores - i - 1; j++) {
                if (profesores[j].calcularSalarioMensual() > profesores[j + 1].calcularSalarioMensual()) {
                    Profesor temp = profesores[j];
                    profesores[j] = profesores[j + 1];
                    profesores[j + 1] = temp;
                }
            }
        }
    }

    public void listarEstudiantes() {
        
        for (int i = 0; i < numEstudiantes; i++) {
            JOptionPane.showMessageDialog(null,"Lista Estudiantes\n" + estudiantes[i].mostrarInfo() + "\n");
        }
    }

    public void listarProfesores() {
        
        ordenarProfesoresPorSalario();
        for (int i = 0; i < numProfesores; i++) {
            JOptionPane.showMessageDialog(null,"Lista Profesores\n" + profesores[i].mostrarInfo() + "\n");
        }
    }
    
    public Profesor[] getProfesores() {
    return profesores;
    }

    public Estudiante[] getEstudiantes() {
    return estudiantes;
    }

    public int getNumProfesores() {
    return numProfesores;
    }

    public int getNumEstudiantes() {
    return numEstudiantes;
    }

}