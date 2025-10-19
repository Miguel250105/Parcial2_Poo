/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Modelo;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author migue
 */
public class ColegioTestIntegracion {
    
    Colegio colegio;
    Profesor prof1, prof2;
    Estudiante est1, est2;

    @Before
    public void setUp() {
        colegio = new Colegio(5, 5);

        prof1 = new Profesor("Ana", "Calle 1", 3001111111L, "02/02/1980",
                             12345L, "Matemáticas", 50, 160);
        prof2 = new Profesor("Juan", "Calle 2", 3002222222L, "03/03/1985",
                             67890L, "Física", 60, 160);

        est1 = new Estudiante("Luis", "Calle 3", 3003333333L, "04/04/2000",
                              "E123", 4.0, 6.0);
        est2 = new Estudiante("Sofía", "Calle 4", 3004444444L, "05/05/2001",
                              "E124", 7.0, 9.0);

        colegio.agregarProfesor(prof1);
        colegio.agregarProfesor(prof2);
        colegio.agregarEstudiante(est1);
        colegio.agregarEstudiante(est2);
    }

    @Test
    public void testAgregarYOrdenarProfesores() {
        colegio.ordenarProfesoresPorSalario();

        // Acceder usando los métodos get
        Profesor[] profs = colegio.getProfesores();

        assertNotNull(profs[0]);
        assertNotNull(profs[1]);

        // el profesor con menor salario debe ir primero
        assertTrue(profs[0].calcularSalarioMensual() <= profs[1].calcularSalarioMensual());
    }

    @Test
    public void testListarEstudiantes() {
        Estudiante[] ests = colegio.getEstudiantes();

        assertNotNull(ests[0]);
        assertNotNull(ests[1]);

        assertTrue(ests[0].mostrarInfo().contains("Luis"));
        assertTrue(ests[1].mostrarInfo().contains("Sofía"));
    }
    
}
