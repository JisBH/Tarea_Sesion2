package paquete;

public class Empleado {
	
	public enum TipoEmpleado{VENDEDOR,ENCARGADO};
	
	public static float calculoNominaBruta(TipoEmpleado tipo, float ventasMes, float horasExtra) {
		float salario_base = 0;
		
		if(tipo == TipoEmpleado.VENDEDOR) {
			salario_base = 2000;
		}
		else if(tipo == TipoEmpleado.ENCARGADO) {
			salario_base = 2500;
		}
		if(ventasMes >= 1000 && ventasMes < 1500) {
			salario_base += 100;
		}
		else if(ventasMes >= 1500) {
			salario_base += 200;
		}
		if(horasExtra >= 1) {
			salario_base += (horasExtra*30);
		}
		
		return salario_base;
	}
	
	public static float calculoNominaNeta(float nominaBruta) {
		float retencion = 0, nominaNeta = nominaBruta;
		
		if (nominaBruta > 2100 && nominaBruta < 2500) {
			retencion = (float) 0.15;
			nominaNeta = nominaBruta * (1-retencion);
		}
		else if (nominaBruta >= 2500) {
			retencion = (float) 0.18;
			nominaNeta = nominaBruta * (1-retencion);
		}
		
		return nominaNeta; 
	 }
}
