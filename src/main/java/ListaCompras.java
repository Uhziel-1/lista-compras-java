import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ListaCompras {

    // SonarLint exige usar un Logger en lugar de System.out.println
    private static final Logger LOGGER = Logger.getLogger(ListaCompras.class.getName());
    
    // SonarLint prefiere usar la interfaz List en lugar de ArrayList
    private final List<String> productos;

    public ListaCompras() {
        this.productos = new ArrayList<>();
    }

    // 1. Agregar producto
    public void agregarProducto(String producto) {
        if (producto == null || producto.trim().isEmpty()) {
            LOGGER.log(Level.WARNING, "Error: El producto no puede estar vacío.");
            return;
        }

        if (!productos.contains(producto)) {
            productos.add(producto);
            LOGGER.log(Level.INFO, () -> "Producto agregado: " + producto);
        } else {
            LOGGER.log(Level.WARNING, () -> "El producto '" + producto + "' ya está en la lista.");
        }
    }

    // 2. Eliminar producto
    public void eliminarProducto(String producto) {
        if (productos.remove(producto)) {
            LOGGER.log(Level.INFO, () -> "Producto eliminado: " + producto);
        } else {
            LOGGER.log(Level.WARNING, () -> "No se encontró el producto '" + producto + "' para eliminar.");
        }
    }

    // 3. Mostrar lista
    public void mostrarLista() {
        if (productos.isEmpty()) {
            LOGGER.log(Level.INFO, "La lista de compras está vacía.");
            return;
        }

        LOGGER.log(Level.INFO, "--- Lista de Compras ---");
        for (int i = 0; i < productos.size(); i++) {
            String mensaje = (i + 1) + ". " + productos.get(i);
            LOGGER.log(Level.INFO, mensaje);
        }
    }

    // 4. Buscar producto
    public boolean buscarProducto(String producto) {
        boolean encontrado = productos.contains(producto);
        if (encontrado) {
            LOGGER.log(Level.INFO, () -> "El producto '" + producto + "' SÍ está en la lista.");
        } else {
            LOGGER.log(Level.INFO, () -> "El producto '" + producto + "' NO se encuentra en la lista.");
        }
        return encontrado;
    }

    // 5. Contar productos
    public int contarProductos() {
        return productos.size();
    }

    // Método main para probar
    public static void main(String[] args) {
        ListaCompras miLista = new ListaCompras();

        miLista.agregarProducto("Leche");
        miLista.agregarProducto("Pan");
        miLista.agregarProducto("Huevos");
        
        miLista.agregarProducto("Pan"); // Duplicado intencional

        miLista.mostrarLista();

        miLista.buscarProducto("Pan");
        miLista.eliminarProducto("Leche");
        
        String total = "Total de productos a comprar: " + miLista.contarProductos();
        LOGGER.log(Level.INFO, total);
    }
}