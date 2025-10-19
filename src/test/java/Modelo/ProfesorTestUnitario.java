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
public class ProfesorTestUnitario {
    
     @Test
    public void testCalcularSalarioMensual() {
        Profesor prof = new Profesor("Ana", "Calle 1", 3001111111L, "02/02/1980",
                                     12345L, "Matemáticas", 50, 160);
        double salarioEsperado = 50 * 160 * 1.2;
        assertEquals(salarioEsperado, prof.calcularSalarioMensual(), 0.001);
    }

    @Test
    public void testCalcularPrestaciones() {
        Profesor prof = new Profesor("Ana", "Calle 1", 3001111111L, "02/02/1980",
                                     12345L, "Matemáticas", 50, 160);
        double prestacionesEsperadas = prof.calcularSalarioMensual() * 0.17;
        assertEquals(prestacionesEsperadas, prof.calcularPrestaciones(), 0.001);
    }

    @Test
    public void testMostrarInfoProfesor() {
        Profesor prof = new Profesor("Ana", "Calle 1", 3001111111L, "02/02/1980",
                                     12345L, "Matemáticas", 50, 160);
        String info = prof.mostrarInfo();
        assertTrue(info.contains("Ana"));
        assertTrue(info.contains("Cédula"));
        assertTrue(info.contains("Salario mensual"));
    }
    
}
