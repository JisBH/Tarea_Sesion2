package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import paquete.Empleado;

class EmpleadoTest {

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
	void testNominaBruta() {
		assertEquals(2130,Empleado.calculoNominaBruta(Empleado.TipoEmpleado.VENDEDOR, 1000, 1));
		assertEquals(2500,Empleado.calculoNominaBruta(Empleado.TipoEmpleado.ENCARGADO, 999, 0));
		assertEquals(2760,Empleado.calculoNominaBruta(Empleado.TipoEmpleado.ENCARGADO, 1500, 2));
		assertEquals(2600,Empleado.calculoNominaBruta(Empleado.TipoEmpleado.ENCARGADO, 1499, 0));
	}
	
	@Test
	void testNominaNeta() {
		assertEquals(2100,Empleado.calculoNominaNeta(2100));
		assertEquals(1785,(int)Empleado.calculoNominaNeta(2101));
		assertEquals(2124,(int)Empleado.calculoNominaNeta(2499));
		assertEquals(2050,Empleado.calculoNominaNeta(2500));
	}

}
