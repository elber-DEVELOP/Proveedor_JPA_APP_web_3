package com.restaurante.servlet;

import com.restaurante.ejb.ProveedorFacade;
import com.restaurante.entity.Proveedor;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet que maneja todas las operaciones CRUD para la entidad Proveedor
 * 
 * @author Sistema de Gestión Sabor Paisa
 * @version 1.0
 */
@WebServlet(name = "ProveedorServlet", urlPatterns = {"/ProveedorServlet"})
public class ProveedorServlet extends HttpServlet {

    private ProveedorFacade proveedorFacade;
    
    @Override
    public void init() throws ServletException {
        super.init();
        proveedorFacade = new ProveedorFacade();
    }

    /**
     * Procesa las peticiones GET (listar y buscar proveedores)
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String accion = request.getParameter("accion");
        
        try {
            // Siempre listar proveedores por defecto
            if (accion == null || accion.equals("listar")) {
                listarProveedores(request, response);
            } else if (accion.equals("editar")) {
                mostrarFormularioEdicion(request, response);
            } else if (accion.equals("buscar")) {
                buscarProveedores(request, response);
            } else {
                listarProveedores(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            manejarError(request, response, "Error en operación GET: " + e.getMessage());
        }
    }

    /**
     * Procesa las peticiones POST (crear, actualizar, eliminar)
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Configurar la codificación para caracteres especiales
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        String accion = request.getParameter("accion");
        
        try {
            if (accion == null) {
                manejarError(request, response, "Acción no especificada");
                return;
            }
            
            switch (accion) {
                case "crear":
                    crearProveedor(request, response);
                    break;
                case "actualizar":
                    actualizarProveedor(request, response);
                    break;
                case "eliminar":
                    eliminarProveedor(request, response);
                    break;
                default:
                    listarProveedores(request, response);
                    break;
            }
        } catch (Exception e) {
            manejarError(request, response, "Error en operación POST: " + e.getMessage());
        }
    }

    /**
     * Lista todos los proveedores
     */
    private void listarProveedores(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Proveedor> listaProveedores = proveedorFacade.listarTodos();
            Long totalProveedores = proveedorFacade.contarProveedores();
            
            request.setAttribute("listaProveedores", listaProveedores);
            request.setAttribute("totalProveedores", totalProveedores);
            request.setAttribute("mensaje", request.getParameter("mensaje"));
            request.setAttribute("tipoMensaje", request.getParameter("tipoMensaje"));
            
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Error al listar proveedores: " + e.getMessage(), e);
        }
    }

    /**
     * Crea un nuevo proveedor (INSERT)
     */
    private void crearProveedor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Proveedor proveedor = extraerDatosProveedor(request);
            
            proveedorFacade.crear(proveedor);
            
            String mensaje = "Proveedor creado exitosamente: " + proveedor.getNombre();
            response.sendRedirect("ProveedorServlet?mensaje=" + 
                    java.net.URLEncoder.encode(mensaje, "UTF-8") + "&tipoMensaje=success");
            
        } catch (Exception e) {
            manejarError(request, response, "Error al crear proveedor: " + e.getMessage());
        }
    }

    /**
     * Actualiza un proveedor existente (UPDATE)
     */
    private void actualizarProveedor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String idStr = request.getParameter("idProveedor");
            if (idStr == null || idStr.trim().isEmpty()) {
                throw new Exception("ID de proveedor no especificado");
            }
            
            Integer id = Integer.parseInt(idStr);
            Proveedor proveedor = proveedorFacade.buscarPorId(id);
            
            if (proveedor == null) {
                throw new Exception("No se encontró el proveedor con ID: " + id);
            }
            
            // Actualizar los datos
            proveedor.setNombre(request.getParameter("nombre"));
            proveedor.setNit(request.getParameter("nit"));
            proveedor.setTelefono(request.getParameter("telefono"));
            proveedor.setDireccion(request.getParameter("direccion"));
            
            proveedorFacade.actualizar(proveedor);
            
            String mensaje = "Proveedor actualizado exitosamente: " + proveedor.getNombre();
            response.sendRedirect("ProveedorServlet?mensaje=" + 
                    java.net.URLEncoder.encode(mensaje, "UTF-8") + "&tipoMensaje=success");
            
        } catch (Exception e) {
            manejarError(request, response, "Error al actualizar proveedor: " + e.getMessage());
        }
    }

    /**
     * Elimina un proveedor (DELETE)
     */
    private void eliminarProveedor(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String idStr = request.getParameter("idProveedor");
            if (idStr == null || idStr.trim().isEmpty()) {
                throw new Exception("ID de proveedor no especificado");
            }
            
            Integer id = Integer.parseInt(idStr);
            Proveedor proveedor = proveedorFacade.buscarPorId(id);
            
            if (proveedor == null) {
                throw new Exception("No se encontró el proveedor con ID: " + id);
            }
            
            String nombreProveedor = proveedor.getNombre();
            proveedorFacade.eliminar(id);
            
            String mensaje = "Proveedor eliminado exitosamente: " + nombreProveedor;
            response.sendRedirect("ProveedorServlet?mensaje=" + 
                    java.net.URLEncoder.encode(mensaje, "UTF-8") + "&tipoMensaje=success");
            
        } catch (Exception e) {
            manejarError(request, response, "Error al eliminar proveedor: " + e.getMessage());
        }
    }

    /**
     * Muestra el formulario de edición con los datos del proveedor
     */
    private void mostrarFormularioEdicion(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String idStr = request.getParameter("id");
            if (idStr == null || idStr.trim().isEmpty()) {
                throw new Exception("ID de proveedor no especificado");
            }
            
            Integer id = Integer.parseInt(idStr);
            Proveedor proveedor = proveedorFacade.buscarPorId(id);
            
            if (proveedor == null) {
                throw new Exception("No se encontró el proveedor con ID: " + id);
            }
            
            request.setAttribute("proveedorEditar", proveedor);
            request.setAttribute("listaProveedores", proveedorFacade.listarTodos());
            request.setAttribute("totalProveedores", proveedorFacade.contarProveedores());
            
            request.getRequestDispatcher("index.jsp").forward(request, response);
            
        } catch (Exception e) {
            manejarError(request, response, "Error al cargar proveedor para edición: " + e.getMessage());
        }
    }

    /**
     * Busca proveedores por nombre
     */
    private void buscarProveedores(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String termino = request.getParameter("termino");
            List<Proveedor> listaProveedores;
            
            if (termino == null || termino.trim().isEmpty()) {
                listaProveedores = proveedorFacade.listarTodos();
            } else {
                listaProveedores = proveedorFacade.buscarPorNombre(termino);
            }
            
            request.setAttribute("listaProveedores", listaProveedores);
            request.setAttribute("totalProveedores", (long) listaProveedores.size());
            request.setAttribute("terminoBusqueda", termino);
            
            request.getRequestDispatcher("index.jsp").forward(request, response);
            
        } catch (Exception e) {
            manejarError(request, response, "Error al buscar proveedores: " + e.getMessage());
        }
    }

    /**
     * Extrae los datos del proveedor desde el request
     */
    private Proveedor extraerDatosProveedor(HttpServletRequest request) throws Exception {
        String nombre = request.getParameter("nombre");
        String nit = request.getParameter("nit");
        String telefono = request.getParameter("telefono");
        String direccion = request.getParameter("direccion");
        
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new Exception("El nombre del proveedor es obligatorio");
        }
        
        Proveedor proveedor = new Proveedor();
        proveedor.setNombre(nombre.trim());
        proveedor.setNit(nit != null && !nit.trim().isEmpty() ? nit.trim() : null);
        proveedor.setTelefono(telefono != null && !telefono.trim().isEmpty() ? telefono.trim() : null);
        proveedor.setDireccion(direccion != null && !direccion.trim().isEmpty() ? direccion.trim() : null);
        
        return proveedor;
    }

    /**
     * Maneja los errores y redirige a la página principal con el mensaje
     */
    private void manejarError(HttpServletRequest request, HttpServletResponse response, String mensaje)
            throws ServletException, IOException {
        try {
            response.sendRedirect("ProveedorServlet?mensaje=" + 
                    java.net.URLEncoder.encode(mensaje, "UTF-8") + "&tipoMensaje=error");
        } catch (Exception e) {
            request.setAttribute("mensaje", mensaje);
            request.setAttribute("tipoMensaje", "error");
            request.setAttribute("listaProveedores", proveedorFacade.listarTodos());
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Servlet para gestión CRUD de proveedores - Sabor Paisa";
    }
}
