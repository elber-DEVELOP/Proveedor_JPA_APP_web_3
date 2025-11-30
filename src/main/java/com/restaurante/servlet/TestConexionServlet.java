package com.restaurante.servlet;

import com.restaurante.ejb.ProveedorFacade;
import com.restaurante.entity.Proveedor;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet de prueba para verificar la conexión a la base de datos
 */
@WebServlet(name = "TestConexionServlet", urlPatterns = {"/test"})
public class TestConexionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Test de Conexión - Sabor Paisa</title>");
        out.println("<style>");
        out.println("body { font-family: Arial; margin: 40px; background: #f5f5f5; }");
        out.println(".success { color: green; background: #e8f5e9; padding: 15px; border-radius: 5px; }");
        out.println(".error { color: red; background: #ffebee; padding: 15px; border-radius: 5px; }");
        out.println("table { border-collapse: collapse; width: 100%; margin-top: 20px; background: white; }");
        out.println("th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }");
        out.println("th { background-color: #2c3e50; color: white; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<h1>🔍 Test de Conexión a Base de Datos</h1>");
        
        try {
            ProveedorFacade facade = new ProveedorFacade();
            List<Proveedor> proveedores = facade.listarTodos();
            Long total = facade.contarProveedores();
            
            out.println("<div class='success'>");
            out.println("<h2>✅ Conexión Exitosa</h2>");
            out.println("<p><strong>Base de datos:</strong> sabor_paisa</p>");
            out.println("<p><strong>Tabla:</strong> proveedor</p>");
            out.println("<p><strong>Total de registros:</strong> " + total + "</p>");
            out.println("</div>");
            
            if (proveedores != null && !proveedores.isEmpty()) {
                out.println("<h2>📋 Proveedores en la Base de Datos:</h2>");
                out.println("<table>");
                out.println("<tr>");
                out.println("<th>ID</th>");
                out.println("<th>Nombre</th>");
                out.println("<th>NIT</th>");
                out.println("<th>Teléfono</th>");
                out.println("<th>Dirección</th>");
                out.println("</tr>");
                
                for (Proveedor p : proveedores) {
                    out.println("<tr>");
                    out.println("<td>" + p.getIdProveedor() + "</td>");
                    out.println("<td>" + p.getNombre() + "</td>");
                    out.println("<td>" + (p.getNit() != null ? p.getNit() : "N/A") + "</td>");
                    out.println("<td>" + (p.getTelefono() != null ? p.getTelefono() : "N/A") + "</td>");
                    out.println("<td>" + (p.getDireccion() != null ? p.getDireccion() : "N/A") + "</td>");
                    out.println("</tr>");
                }
                
                out.println("</table>");
            } else {
                out.println("<p>⚠️ No hay proveedores registrados en la base de datos.</p>");
            }
            
            out.println("<br><br>");
            out.println("<p><a href='ProveedorServlet' style='background: #3498db; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px;'>Ir a la Aplicación Principal</a></p>");
            
        } catch (Exception e) {
            out.println("<div class='error'>");
            out.println("<h2>❌ Error de Conexión</h2>");
            out.println("<p><strong>Mensaje:</strong> " + e.getMessage() + "</p>");
            out.println("<h3>Causas posibles:</h3>");
            out.println("<ul>");
            out.println("<li>PostgreSQL no está ejecutándose</li>");
            out.println("<li>Base de datos 'sabor_paisa' no existe</li>");
            out.println("<li>Credenciales incorrectas en persistence.xml</li>");
            out.println("<li>Driver de PostgreSQL no está cargado</li>");
            out.println("</ul>");
            out.println("<h3>Stack Trace:</h3>");
            out.println("<pre>");
            e.printStackTrace(out);
            out.println("</pre>");
            out.println("</div>");
        }
        
        out.println("</body>");
        out.println("</html>");
    }
}
