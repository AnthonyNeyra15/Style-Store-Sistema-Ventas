
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL =
            "jdbc:sqlserver:Usuario;"
            + "databaseName=StyleStoreDB;"
            + "encrypt=true;"
            + "trustServerCertificate=true;"
            + "integratedSecurity=true;";

    // 1. Instancia única
    private static final ConexionBD instancia =
            new ConexionBD();

    // 2. Constructor privado
    private ConexionBD() {
    }

    // 3. Obtener la instancia
    public static ConexionBD getInstancia() {
        return instancia;
    }

    // 4. Obtener una conexión JDBC
    public Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
