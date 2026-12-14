
package Controlador;

import Modelo.Cliente;
import Modelo.ClienteDAO;
import java.util.List;
import java.sql.SQLException;

public class ClienteController {

    private final ClienteDAO clienteDAO;

    public ClienteController() {
        this.clienteDAO = new ClienteDAO();
    }

    // REGISTRAR CLIENTE
    public boolean registrarCliente(
            String dni,
            String nombres,
            String apellidos,
            String direccion,
            String telefono,
            String correo) throws SQLException{

        validarDatosObligatorios(nombres, apellidos, telefono);

        Cliente cliente = new Cliente(
                dni,
                nombres,
                apellidos,
                convertirOpcional(direccion),
                telefono,
                convertirOpcional(correo)
        );

        return clienteDAO.registrar(cliente) == 1;
    }

    // BUSCAR CLIENTES
    public List<Cliente> buscarClientes(String texto) throws SQLException {

        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException(
                    "Ingrese un DNI, nombre o apellido para buscar."
            );
        }

        return clienteDAO.buscar(texto.trim());
    }

    // ACTUALIZAR CLIENTE
    public boolean actualizarCliente (
            String dni,
            String nombres,
            String apellidos,
            String direccion,
            String telefono,
            String correo) throws SQLException{

        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException(
                    "Seleccione un cliente para actualizar."
            );
        }

        validarDatosObligatorios(nombres, apellidos, telefono);

        Cliente cliente = new Cliente(
                dni,
                nombres,
                apellidos,
                convertirOpcional(direccion),
                telefono,
                convertirOpcional(correo)
        );

        return clienteDAO.actualizar(cliente) == 1;
    }

    // VALIDAR DATOS OBLIGATORIOS
    private void validarDatosObligatorios(
            String nombres,
            String apellidos,
            String telefono) {

        if (nombres == null || nombres.isBlank()
                || apellidos == null || apellidos.isBlank()
                || telefono == null || telefono.isBlank()) {

            throw new IllegalArgumentException(
                    "Completa los nombres, apellidos y teléfono."
            );
        }
    }

    // CONVERTIR CAMPOS OPCIONALES VACÍOS A NULL
    private String convertirOpcional(String valor) {

        if (valor == null || valor.isBlank()) {
            return null;
        }

        return valor.trim();
    }

    // ELIMINAR CLIENTE
    public boolean eliminarCliente(String dni) throws SQLException{

        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException(
                    "Seleccione un cliente para eliminar."
            );
        }

        return clienteDAO.eliminar(dni) == 1;
    }
}
