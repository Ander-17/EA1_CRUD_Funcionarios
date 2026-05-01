
package dao;

import java.util.List;
import model.Cargo;

public interface CargoDAO {

    boolean crear(Cargo cargo);
    List<Cargo> listar();
    boolean editar(Cargo cargo);
    boolean eliminar(int idCargo);
    
}