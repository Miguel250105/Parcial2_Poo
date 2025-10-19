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
public class EstudianteTestUnitario {
    
     @Test
    public void testCalcularNotaDefinitiva() {
        Estudiante est = new Estudiante("Luis", "Calle 2", 3002222222L, "03/03/2000",
                                        "E123", 4.0, 6.0);
        assertEquals(5.0, est.calcularNotaDefinitiva(), 0.001);
    }

    @Test
    public void testCalcularNotaDefinitivaConPesos() {
        Estudiante est = new Estudiante("Luis", "Calle 2", 3002222222L, "03/03/2000",
                                        "E123", 4.0, 6.0);
        double nuevaNota = est.calcularNotaDefinitiva(1, 2);
        double esperado = (4.0 * 1 + 6.0 * 2) / 3;
        assertEquals(esperado, nuevaNota, 0.001);
        assertEquals(nuevaNota, est.calcularNotaDefinitiva(), 0.001);
    }

    @Test
    public void testMostrarInfoEstudiante() {
        Estudiante est = new Estudiante("Luis", "Calle 2", 3002222222L, "03/03/2000",
                                        "E123", 4.0, 6.0);
        String info = est.mostrarInfo();
        assertTrue(info.contains("Luis"));
        assertTrue(info.contains("Código"));
        assertTrue(info.contains("Nota definitiva"));
    }
    
}
