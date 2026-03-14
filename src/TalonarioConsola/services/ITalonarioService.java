package TalonarioConsola.services;

import java.util.List;

import TalonarioConsola.model.Talonario;

public interface ITalonarioService {

	
	public boolean guardar (Talonario talonario); //Guardar talonario
	public Talonario recuperar (Talonario talonario); //Recuperar talonario en base el objeto, dentro del objeto esta el carnet
	public List<Talonario> recuperarTalonarios();
	public Talonario modificar (Talonario talonario);
	public boolean eliminar (Talonario talonario);
}
