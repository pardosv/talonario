package TalonarioConsola;

import TalonarioConsola.model.Talonario;

public class TalonarioConsola{
	

	public static void main(String[] args) {
		
		//guardar();
		modificar();
		
	}
	private static void modificar() {
		Talonario talonario = new Talonario();
		talonario.setId(1);
		talonario.setCarnet("SS100601");
		talonario.setDescripcion("Matricula");
		talonario.setFecha("10-01-2026");
		talonario.setEstado("P");
		
		boolean r = talonario.guardar(talonario);
		
		if (r)
			System.out.println("Registro guardado correctamente");
		else
			System.out.println("error al guardar");
		
		
		talonario.guardar(talonario);
			

	}
	
	
	private static void guardar() {
		Talonario talonario = new Talonario();
		talonario.setId(1);
		talonario.setCarnet("SS100600");
		talonario.setDescripcion("Matricula, Cuota 1");
		talonario.setFecha("10-01-2026");
		talonario.setEstado("A");
		
		boolean r = talonario.guardar(talonario);
		
		if (r)
			System.out.println("Registro guardado correctamente");
		else
			System.out.println("error al guardar");
		
		
		talonario.guardar(talonario);
			
		
	}

}
