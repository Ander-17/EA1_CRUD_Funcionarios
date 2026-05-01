
package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Funcionario;
import util.ConexionBD;

public class FuncionarioDAOImpl implements FuncionarioDAO {

    // ==========================================
    // 1. Método crear
    // ==========================================
    @Override
    public boolean crear(Funcionario funcionario) {
        String sql = "{call sp_crear_funcionario(?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        
        try (Connection con = ConexionBD.conectar();
             CallableStatement cs = con.prepareCall(sql)) {
            cs.setString(1, funcionario.getDocumento());
            cs.setString(2, funcionario.getNombres());
            cs.setString(3, funcionario.getApellidos());
            cs.setString(4, funcionario.getEstadoCivil());
            cs.setString(5, funcionario.getGenero());
            cs.setString(6, funcionario.getDireccion());
            cs.setString(7, funcionario.getTelefono());
            cs.setDate(8, funcionario.getFechaNacimiento());
            cs.setInt(9, funcionario.getIdCargo());
            
            cs.execute();
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error interno al crear funcionario: " + e.getMessage());
            return false;
        }
    }

    // ==========================================
    // 2. Método listar
    // ==========================================
    @Override
    public List<Funcionario> listar() {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "{call sp_listar_funcionarios()}";
        
        try (Connection con = ConexionBD.conectar();
             CallableStatement cs = con.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {
            
            while (rs.next()) {
                Funcionario func = new Funcionario();
                func.setIdFuncionario(rs.getInt("id_funcionario"));
                func.setDocumento(rs.getString("documento"));
                func.setNombres(rs.getString("nombres"));
                func.setApellidos(rs.getString("apellidos"));
                func.setEstadoCivil(rs.getString("estado_civil"));
                func.setGenero(rs.getString("genero"));
                func.setDireccion(rs.getString("direccion"));
                func.setTelefono(rs.getString("telefono"));
                func.setFechaNacimiento(rs.getDate("fecha_nacimiento"));
                func.setIdCargo(rs.getInt("id_cargo"));
                func.setNombreCargo(rs.getString("nombre_cargo"));
                
                lista.add(func);
            }
            
        } catch (SQLException e) {
            System.err.println("Error interno al listar funcionarios: " + e.getMessage());
        }
        return lista;
    }

    // ==========================================
    // 3. Método editar
    // ==========================================
    @Override
    public boolean editar(Funcionario funcionario) {
        String sql = "{call sp_editar_funcionario(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}";
        
        try (Connection con = ConexionBD.conectar();
             CallableStatement cs = con.prepareCall(sql)) {
            
            cs.setInt(1, funcionario.getIdFuncionario());
            cs.setString(2, funcionario.getDocumento());
            cs.setString(3, funcionario.getNombres());
            cs.setString(4, funcionario.getApellidos());
            cs.setString(5, funcionario.getEstadoCivil());
            cs.setString(6, funcionario.getGenero());
            cs.setString(7, funcionario.getDireccion());
            cs.setString(8, funcionario.getTelefono());
            cs.setDate(9, funcionario.getFechaNacimiento());
            cs.setInt(10, funcionario.getIdCargo());
            
            cs.execute();
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error interno al editar funcionario: " + e.getMessage());
            return false;
        }
    }

    // ==========================================
    // 4. Método eliminar
    // ==========================================
    @Override
    public boolean eliminar(int idFuncionario) {
        String sql = "{call sp_eliminar_funcionario(?)}";
        
        try (Connection con = ConexionBD.conectar();
             CallableStatement cs = con.prepareCall(sql)) {
            
            cs.setInt(1, idFuncionario);
            cs.execute();
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error interno al eliminar funcionario: " + e.getMessage());
            return false;
        }
    }
}
