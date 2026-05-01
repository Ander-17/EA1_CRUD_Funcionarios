
package dao;

import java.util.List;
import model.Funcionario;

public interface FuncionarioDAO {

    boolean crear(Funcionario funcionario);
    List<Funcionario> listar();
    boolean editar(Funcionario funcionario);
    boolean eliminar(int idFuncionario);
    
}