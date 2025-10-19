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
public class PersonaTestUnitario {
    
    @Test
    public void testMostrarInfoPersona() {
        Persona persona = new Persona("Miguel", "Calle 123", 3001234567L, "01/01/1990");
        String info = persona.mostrarInfo();
        assertTrue(info.contains("Miguel"));
        assertTrue(info.contains("Calle 123"));
    } 
}
