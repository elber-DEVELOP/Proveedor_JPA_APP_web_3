<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>Gestión de Proveedores - Sabor Paisa</title>
    
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Font Awesome -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    
    <style>
        :root {
            --primary-color: #2c3e50;
            --secondary-color: #e74c3c;
            --success-color: #27ae60;
            --warning-color: #f39c12;
            --info-color: #3498db;
            --light-bg: #ecf0f1;
            --card-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
        }
        
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            padding: 20px 0;
        }
        
        .main-container {
            max-width: 1400px;
            margin: 0 auto;
            padding: 0 15px;
        }
        
        .header {
            background: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: var(--card-shadow);
            margin-bottom: 30px;
            text-align: center;
        }
        
        .header h1 {
            color: var(--primary-color);
            font-weight: 700;
            margin-bottom: 10px;
            font-size: 2.5rem;
        }
        
        .header p {
            color: #7f8c8d;
            font-size: 1.1rem;
            margin: 0;
        }
        
        .logo-text {
            color: var(--secondary-color);
        }
        
        .card {
            border: none;
            border-radius: 15px;
            box-shadow: var(--card-shadow);
            margin-bottom: 30px;
            transition: transform 0.3s ease;
        }
        
        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 15px rgba(0, 0, 0, 0.2);
        }
        
        .card-header {
            background: linear-gradient(135deg, var(--primary-color) 0%, #34495e 100%);
            color: white;
            border-radius: 15px 15px 0 0 !important;
            padding: 20px;
            font-weight: 600;
            font-size: 1.2rem;
        }
        
        .btn-custom {
            border-radius: 8px;
            padding: 10px 25px;
            font-weight: 500;
            transition: all 0.3s ease;
            border: none;
        }
        
        .btn-primary-custom {
            background: linear-gradient(135deg, var(--info-color) 0%, #2980b9 100%);
            color: white;
        }
        
        .btn-primary-custom:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 8px rgba(52, 152, 219, 0.4);
        }
        
        .btn-success-custom {
            background: linear-gradient(135deg, var(--success-color) 0%, #229954 100%);
            color: white;
        }
        
        .btn-success-custom:hover {
            transform: translateY(-2px);
            box-shadow: 0 4px 8px rgba(39, 174, 96, 0.4);
        }
        
        .btn-warning-custom {
            background: linear-gradient(135deg, var(--warning-color) 0%, #e67e22 100%);
            color: white;
        }
        
        .btn-danger-custom {
            background: linear-gradient(135deg, var(--secondary-color) 0%, #c0392b 100%);
            color: white;
        }
        
        .form-control, .form-select {
            border-radius: 8px;
            border: 2px solid #e0e0e0;
            padding: 12px;
            transition: all 0.3s ease;
        }
        
        .form-control:focus, .form-select:focus {
            border-color: var(--info-color);
            box-shadow: 0 0 0 0.2rem rgba(52, 152, 219, 0.25);
        }
        
        .form-label {
            font-weight: 500;
            color: var(--primary-color);
            margin-bottom: 8px;
        }
        
        .table {
            margin-bottom: 0;
        }
        
        .table thead th {
            background: var(--primary-color);
            color: white;
            font-weight: 600;
            border: none;
            padding: 15px;
            text-align: center;
            vertical-align: middle;
        }
        
        .table tbody td {
            padding: 15px;
            vertical-align: middle;
            text-align: center;
        }
        
        .table tbody tr {
            transition: background-color 0.3s ease;
        }
        
        .table tbody tr:hover {
            background-color: #f8f9fa;
        }
        
        .alert {
            border-radius: 10px;
            border: none;
            padding: 15px 20px;
            font-weight: 500;
        }
        
        .badge {
            padding: 8px 15px;
            border-radius: 20px;
            font-weight: 500;
        }
        
        .stats-card {
            background: white;
            padding: 25px;
            border-radius: 15px;
            box-shadow: var(--card-shadow);
            text-align: center;
            margin-bottom: 30px;
        }
        
        .stats-card i {
            font-size: 3rem;
            margin-bottom: 15px;
            color: var(--info-color);
        }
        
        .stats-card h3 {
            color: var(--primary-color);
            font-weight: 700;
            margin-bottom: 5px;
        }
        
        .stats-card p {
            color: #7f8c8d;
            margin: 0;
        }
        
        .action-buttons {
            display: flex;
            gap: 5px;
            justify-content: center;
            flex-wrap: wrap;
        }
        
        .action-buttons .btn {
            padding: 8px 15px;
            font-size: 0.9rem;
        }
        
        .search-box {
            position: relative;
        }
        
        .search-box i {
            position: absolute;
            left: 15px;
            top: 50%;
            transform: translateY(-50%);
            color: #7f8c8d;
        }
        
        .search-box input {
            padding-left: 45px;
        }
        
        @media (max-width: 768px) {
            .header h1 {
                font-size: 1.8rem;
            }
            
            .action-buttons {
                flex-direction: column;
            }
            
            .action-buttons .btn {
                width: 100%;
            }
        }
    </style>
</head>
<body>
    <div class="main-container">
        <!-- Header -->
        <div class="header">
            <h1><i class="fas fa-utensils"></i> <span class="logo-text">Sabor Paisa</span></h1>
            <p>Sistema de Gestión de Proveedores</p>
        </div>
        
        <!-- Estadísticas -->
        <div class="row">
            <div class="col-md-4">
                <div class="stats-card">
                    <i class="fas fa-truck"></i>
                    <h3>${totalProveedores != null ? totalProveedores : 0}</h3>
                    <p>Proveedores Registrados</p>
                </div>
            </div>
            <div class="col-md-4">
                <div class="stats-card">
                    <i class="fas fa-database"></i>
                    <h3>PostgreSQL</h3>
                    <p>Base de Datos</p>
                </div>
            </div>
            <div class="col-md-4">
                <div class="stats-card">
                    <i class="fas fa-code"></i>
                    <h3>JPA</h3>
                    <p>Java Persistence API</p>
                </div>
            </div>
        </div>
        
        <!-- Mensajes de alerta -->
        <c:if test="${not empty mensaje}">
            <div class="alert alert-${tipoMensaje == 'success' ? 'success' : 'danger'} alert-dismissible fade show" role="alert">
                <i class="fas fa-${tipoMensaje == 'success' ? 'check-circle' : 'exclamation-triangle'}"></i>
                <strong>${tipoMensaje == 'success' ? '¡Éxito!' : '¡Error!'}</strong> ${mensaje}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>
        
        <!-- Formulario de Proveedor -->
        <div class="card">
            <div class="card-header">
                <i class="fas fa-${proveedorEditar != null ? 'edit' : 'plus-circle'}"></i>
                ${proveedorEditar != null ? 'Editar Proveedor' : 'Registrar Nuevo Proveedor'}
            </div>
            <div class="card-body">
                <form action="ProveedorServlet" method="POST" id="formProveedor">
                    <input type="hidden" name="accion" value="${proveedorEditar != null ? 'actualizar' : 'crear'}">
                    <c:if test="${proveedorEditar != null}">
                        <input type="hidden" name="idProveedor" value="${proveedorEditar.idProveedor}">
                    </c:if>
                    
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="nombre" class="form-label">
                                <i class="fas fa-building"></i> Nombre del Proveedor *
                            </label>
                            <input type="text" 
                                   class="form-control" 
                                   id="nombre" 
                                   name="nombre" 
                                   value="${proveedorEditar != null ? proveedorEditar.nombre : ''}"
                                   placeholder="Ej: DistriCarne S.A."
                                   required 
                                   minlength="3" 
                                   maxlength="100">
                        </div>
                        
                        <div class="col-md-6 mb-3">
                            <label for="nit" class="form-label">
                                <i class="fas fa-id-card"></i> NIT
                            </label>
                            <input type="text" 
                                   class="form-control" 
                                   id="nit" 
                                   name="nit" 
                                   value="${proveedorEditar != null ? proveedorEditar.nit : ''}"
                                   placeholder="Ej: 900123456-1"
                                   maxlength="20">
                        </div>
                    </div>
                    
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label for="telefono" class="form-label">
                                <i class="fas fa-phone"></i> Teléfono
                            </label>
                            <input type="tel" 
                                   class="form-control" 
                                   id="telefono" 
                                   name="telefono" 
                                   value="${proveedorEditar != null ? proveedorEditar.telefono : ''}"
                                   placeholder="Ej: 6045551234"
                                   maxlength="15">
                        </div>
                        
                        <div class="col-md-6 mb-3">
                            <label for="direccion" class="form-label">
                                <i class="fas fa-map-marker-alt"></i> Dirección
                            </label>
                            <input type="text" 
                                   class="form-control" 
                                   id="direccion" 
                                   name="direccion" 
                                   value="${proveedorEditar != null ? proveedorEditar.direccion : ''}"
                                   placeholder="Ej: Calle 10 #25-30, Medellín"
                                   maxlength="150">
                        </div>
                    </div>
                    
                    <div class="text-end">
                        <c:if test="${proveedorEditar != null}">
                            <a href="ProveedorServlet" class="btn btn-secondary btn-custom">
                                <i class="fas fa-times"></i> Cancelar
                            </a>
                        </c:if>
                        <button type="submit" class="btn ${proveedorEditar != null ? 'btn-warning-custom' : 'btn-success-custom'} btn-custom">
                            <i class="fas fa-${proveedorEditar != null ? 'save' : 'plus'}"></i>
                            ${proveedorEditar != null ? 'Actualizar' : 'Guardar'} Proveedor
                        </button>
                    </div>
                </form>
            </div>
        </div>
        
        <!-- Búsqueda -->
        <div class="card">
            <div class="card-header">
                <i class="fas fa-search"></i> Buscar Proveedores
            </div>
            <div class="card-body">
                <form action="ProveedorServlet" method="GET" class="row g-3">
                    <input type="hidden" name="accion" value="buscar">
                    <div class="col-md-10">
                        <div class="search-box">
                            <i class="fas fa-search"></i>
                            <input type="text" 
                                   class="form-control" 
                                   name="termino" 
                                   value="${terminoBusqueda}"
                                   placeholder="Buscar por nombre del proveedor...">
                        </div>
                    </div>
                    <div class="col-md-2">
                        <button type="submit" class="btn btn-primary-custom btn-custom w-100">
                            <i class="fas fa-search"></i> Buscar
                        </button>
                    </div>
                </form>
                <c:if test="${not empty terminoBusqueda}">
                    <div class="mt-3">
                        <a href="ProveedorServlet" class="btn btn-secondary btn-sm">
                            <i class="fas fa-redo"></i> Mostrar todos
                        </a>
                    </div>
                </c:if>
            </div>
        </div>
        
        <!-- Tabla de Proveedores -->
        <div class="card">
            <div class="card-header">
                <i class="fas fa-list"></i> Listado de Proveedores
            </div>
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Nombre</th>
                                <th>NIT</th>
                                <th>Teléfono</th>
                                <th>Dirección</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:choose>
                                <c:when test="${empty listaProveedores}">
                                    <tr>
                                        <td colspan="6" class="text-center py-4">
                                            <i class="fas fa-inbox fa-3x text-muted mb-3"></i>
                                            <p class="text-muted">No hay proveedores registrados</p>
                                        </td>
                                    </tr>
                                </c:when>
                                <c:otherwise>
                                    <c:forEach var="proveedor" items="${listaProveedores}">
                                        <tr>
                                            <td><span class="badge bg-primary">${proveedor.idProveedor}</span></td>
                                            <td><strong>${proveedor.nombre}</strong></td>
                                            <td>${proveedor.nit != null ? proveedor.nit : '<span class="text-muted">N/A</span>'}</td>
                                            <td>${proveedor.telefono != null ? proveedor.telefono : '<span class="text-muted">N/A</span>'}</td>
                                            <td>${proveedor.direccion != null ? proveedor.direccion : '<span class="text-muted">N/A</span>'}</td>
                                            <td>
                                                <div class="action-buttons">
                                                    <a href="ProveedorServlet?accion=editar&id=${proveedor.idProveedor}" 
                                                       class="btn btn-warning btn-sm">
                                                        <i class="fas fa-edit"></i> Editar
                                                    </a>
                                                    <button type="button" 
                                                            class="btn btn-danger btn-sm btn-eliminar" 
                                                            data-id="${proveedor.idProveedor}"
                                                            data-nombre="${proveedor.nombre}">
                                                        <i class="fas fa-trash"></i> Eliminar
                                                    </button>
                                                </div>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </c:otherwise>
                            </c:choose>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
        
        <!-- Footer -->
        <div class="text-center mt-4">
            <p class="text-white">
                <i class="fas fa-code"></i> Aplicación JPA - Sabor Paisa &copy; 2025 | 
                Desarrollado con Java EE, JPA & PostgreSQL
            </p>
        </div>
    </div>
    
    <!-- Formulario oculto para eliminación -->
    <form id="formEliminar" action="ProveedorServlet" method="POST" style="display: none;">
        <input type="hidden" name="accion" value="eliminar">
        <input type="hidden" name="idProveedor" id="idEliminar">
    </form>
    
    <!-- Bootstrap 5 JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- Script para confirmación de eliminación -->
    <script>
        // Manejar eliminación con event delegation
        document.addEventListener('DOMContentLoaded', function() {
            // Agregar event listeners a los botones de eliminar
            document.querySelectorAll('.btn-eliminar').forEach(function(btn) {
                btn.addEventListener('click', function() {
                    var id = this.getAttribute('data-id');
                    var nombre = this.getAttribute('data-nombre');
                    
                    if (confirm('¿Está seguro que desea eliminar el proveedor "' + nombre + '"?\n\nEsta acción no se puede deshacer.')) {
                        document.getElementById('idEliminar').value = id;
                        document.getElementById('formEliminar').submit();
                    }
                });
            });
            
            // Auto-cerrar alertas después de 5 segundos
            setTimeout(function() {
                var alerts = document.querySelectorAll('.alert');
                alerts.forEach(function(alert) {
                    var bsAlert = new bootstrap.Alert(alert);
                    bsAlert.close();
                });
            }, 5000);
        });
    </script>
</body>
</html>
