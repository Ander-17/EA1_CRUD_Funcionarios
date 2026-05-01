
package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Cargo;
import util.ConexionBD;

public class CargoDAOImpl implements CargoDAO {

    // ==========================================
    // 1. Método crear
    // ==========================================
    @Override
    public boolean crear(Cargo cargo) {
        String sql = "{call sp_crear_cargo(?, ?)}";
        
        try (Connection con = ConexionBD.conectar();
             CallableStatement cs = con.prepareCall(sql)) {
            
            cs.setString(1, cargo.getNombreCargo());
            cs.setString(2, cargo.getDescripcion());
            
            cs.execute();
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error interno al crear cargo: " + e.getMessage());
            return false;
        }
    }

    // ==========================================
    // 2. Método para listar
    // ==========================================
    @Override
    public List<Cargo> listar() {
        List<Cargo> lista = new ArrayList<>();
        String sql = "{call sp_listar_cargos()}";
        
        try (Connection con = ConexionBD.conectar();
             CallableStatement cs = con.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {
            
            while (rs.next()) {
                Cargo cargo = new Cargo();
                cargo.setIdCargo(rs.getInt("id_cargo"));
                cargo.setNombreCargo(rs.getString("nombre_cargo"));
                cargo.setDescripcion(rs.getString("descripcion"));
                lista.add(cargo);
            }
            
        } catch (SQLException e) {
            System.err.println("Error interno al listar cargos: " + e.getMessage());
        }
        return lista;
    }

    // ==========================================
    // 3. Método editar 
    // ==========================================
    @Override
    public boolean editar(Cargo cargo) {
        String sql = "{call sp_editar_cargo(?, ?, ?)}";
        
        try (Connection con = ConexionBD.conectar();
             CallableStatement cs = con.prepareCall(sql)) {
            
            cs.setInt(1, cargo.getIdCargo());
            cs.setString(2, cargo.getNombreCargo());
            cs.setString(3, cargo.getDescripcion());
            
            cs.execute();
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error interno al editar cargo: " + e.getMessage());
            return false;
        }
    }

    // ==========================================
    // 4. Método eliminar
    // ==========================================
    @Override
    public boolean eliminar(int idCargo) {
        String sql = "{call sp_eliminar_cargo(?)}";
        
        try (Connection con = ConexionBD.conectar();
             CallableStatement cs = con.prepareCall(sql)) {
            
            cs.setInt(1, idCargo);
            cs.execute();
            return true;
            
        } catch (SQLException e) {
            System.err.println("Error interno al eliminar cargo: " + e.getMessage());
            return false;
        }
    }
}
