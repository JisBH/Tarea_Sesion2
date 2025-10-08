package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import paquete.Calculadora;

class CalculadoraTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testSuma() {
		assertEquals(3,Calculadora.suma(1, 2));
	}
	
	@Test
	void testResta() {
		assertEquals(5,Calculadora.resta(7, 2));
	}
	
	@Test
	void testMultiplica() {
		assertEquals(10,Calculadora.multiplica(2, 5));
	}
	
	@Test
	void testDivide() {
		assertEquals(2,Calculadora.divide(4, 2));
	}
	
	@Test
	void testDividePorCero() {
		assertEquals(-1,Calculadora.divide(2, 0));
	}

}
