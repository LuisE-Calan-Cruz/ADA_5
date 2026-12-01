/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author luisc
 */
public class GestorInventarioTest {
    
    public GestorInventarioTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    @Test
    void precioConDescuentoNormal() {
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(1000.0, 10.0, false);

        // Assert
        assertEquals(900.0, resultado, 0.001);
    }
    
    @Test
    void precioConDescuentoYClienteFrecuente(){
        // Arrange
        GestorInventario gestor = new GestorInventario();

        // Act
        double resultado = gestor.calcularPrecioFinal(1000.0, 10.0, true);

        // Assert
        assertEquals(855.0, resultado, 0.001);
    }
    
    @Test
    void descuentoNegativoLanzaExcepcion(){
        // Arrange
        GestorInventario gestor = new GestorInventario();
        
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> gestor.calcularPrecioFinal(1000.0, -10.0, false));
    }
    
    @Test
    void hayStockExacto(){
        // Arrange
        GestorInventario gestor = new GestorInventario();
        
        // Act
        boolean resultado = gestor.hayStockSuficiente(10, 10);
        
        // Assert
        assertTrue(resultado);
    }
    
    @Test
    void hayStockDeSobra(){
        // Arrange
        GestorInventario gestor = new GestorInventario();
        
        // Act
        boolean resultado = gestor.hayStockSuficiente(10, 5);
        
        // Assert
        assertTrue(resultado);
    }
    
    @Test
    void hayStockInsuficiente(){
        // Arrange
        GestorInventario gestor = new GestorInventario();
        
        // Act
        boolean resultado = gestor.hayStockSuficiente(5, 10);
        
        // Assert
        assertFalse(resultado);
    }
    
    @Test
    void generaCodigoLoteNormal(){
        // Arrange
        GestorInventario gestor = new GestorInventario();
        
        // Act
        String codigo = gestor.generarCodigoLote("Electronica", 5);
        
        // Assert
        assertEquals("ELECTRONICA-5", codigo);
    }
    
    @Test
    void categoriaNulaDevuelveNull(){
        // Arrange
        GestorInventario gestor = new GestorInventario();
        
        // Act
        String codigo = gestor.generarCodigoLote(null, 5);
        
        // Assert
        assertNull(codigo);
    }
    
    @Test
    void numeroLoteCeroLanzaExcepcion(){
        // Arrange
        GestorInventario gestor = new GestorInventario();
        
        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> gestor.generarCodigoLote("Electronica", 0));
    }
}
