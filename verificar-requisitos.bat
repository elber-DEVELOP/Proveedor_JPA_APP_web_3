@echo off
chcp 65001 > nul
echo ============================================
echo  Verificador de Requisitos - Sabor Paisa
echo  Sistema de Gestión de Proveedores JPA
echo ============================================
echo.

echo [1/4] Verificando Java...
java -version 2>&1 | findstr /i "version" > nul
if %errorlevel% equ 0 (
    echo ✓ Java instalado
    java -version 2>&1 | findstr /C:"version"
) else (
    echo ✗ Java NO encontrado
    echo   Descarga JDK 17 desde: https://adoptium.net/
)
echo.

echo [2/4] Verificando Maven...
mvn -version 2>&1 | findstr /i "Apache Maven" > nul
if %errorlevel% equ 0 (
    echo ✓ Maven instalado
    mvn -version 2>&1 | findstr /C:"Apache Maven"
) else (
    echo ✗ Maven NO encontrado
    echo   Descarga Maven desde: https://maven.apache.org/download.cgi
)
echo.

echo [3/4] Verificando PostgreSQL...
sc query postgresql-x64-15 > nul 2>&1
if %errorlevel% equ 0 (
    echo ✓ PostgreSQL instalado y ejecutándose
) else (
    sc query postgresql-x64-14 > nul 2>&1
    if %errorlevel% equ 0 (
        echo ✓ PostgreSQL instalado y ejecutándose
    ) else (
        echo ⚠ PostgreSQL no detectado como servicio
        echo   Verifica manualmente si está instalado
    )
)
echo.

echo [4/4] Verificando estructura del proyecto...
if exist "pom.xml" (
    echo ✓ pom.xml encontrado
) else (
    echo ✗ pom.xml NO encontrado
)

if exist "src\main\java\com\restaurante\entity\Proveedor.java" (
    echo ✓ Entidad Proveedor encontrada
) else (
    echo ✗ Entidad Proveedor NO encontrada
)

if exist "src\main\resources\META-INF\persistence.xml" (
    echo ✓ persistence.xml encontrado
) else (
    echo ✗ persistence.xml NO encontrado
)

if exist "src\main\webapp\index.jsp" (
    echo ✓ index.jsp encontrado
) else (
    echo ✗ index.jsp NO encontrado
)

echo.
echo ============================================
echo  Verificación completada
echo ============================================
echo.
echo Siguiente paso:
echo 1. Ejecutar el script SQL: database\backup_sabor_paisa.sql
echo 2. Actualizar credenciales en: src\main\resources\META-INF\persistence.xml
echo 3. Abrir el proyecto en NetBeans
echo 4. Presionar F6 para ejecutar
echo.
pause
