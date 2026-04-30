package ea1_crud_funcionarios;

import util.ConexionBD;

public class EA1_CRUD_Funcionarios {


    public static void main(String[] args) {
        try {
            com.formdev.flatlaf.FlatDarkLaf.setup();
        } catch (Exception e) {
            System.err.println("No se pudo inicializar FlatLaf. Verifique que la librería esté agregada.");
        }
        
        probarConexion();
        java.awt.EventQueue.invokeLater(() -> {
            view.VentanaInicio inicio = new view.VentanaInicio();
            inicio.setVisible(true);
            inicio.setLocationRelativeTo(null); 
        });
    }

    private static void probarConexion() {
        System.out.println("Iniciando sistema de gestión segura...");
        if (ConexionBD.conectar() != null) {
            System.out.println("Diagnóstico: El sistema está listo para operar.");
        } else {
            System.err.println("Diagnóstico ADVERTENCIA: El sistema arrancó la parte visual, pero no hay comunicación con la base de datos.");
        }
    }
}