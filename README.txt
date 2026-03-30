Sistema de almacen de productos

Descripcion:
Aplicación desarrollada en JAVA con Swing para la gestión de un almacén de productos. 
Permite agregar, editar y eliminar productos, así como registrar movimientos de entrada y salida, 
almacenando la información en archivos JSON para mantener la persistencia de los datos.

Funcionalidades:
- Registro de nuevos productos
- Edición de productos existentes
- Eliminación de productos
- Registro de movimientos de entrada y salida
- Almacenamiento de datos en archivos JSON
- Consulta de historial de movimientos
- Interfaz gráfica desarrollada con PyQt5

Estructura del proyecto:
|
|--Archivos
|   |--Historial_entradas_y_salidas.json
|   |--productos.json
|
|--codigo
|   |--interfaz
|   |   |--AbrirHistorialFrame.java
|   |   |--AgregarProductoFrame.java
|   |   |--BuscarProductoFrame.java
|   |   |--EditarProductoFrame.java
|   |   |--EliminarProductoFrame.java
|   |   |--EntradasSalidasFrame.java
|   |   |--MenuSupervisor.java
|   |   |--PantallaLogin.java
|   |   |--ProductosFrame.java
|   |
|   |--listas
|   |   |--Movimiento.java
|   |   |--Producto.java
|   |
|   |--metodos
|   |   |--JsonUtils.java
|   |   |--Rutas.java
|   |
|   |--Main.java
|
|--README


Ejecutar con java

1. Clonar el repositorio:

2. Entrar a la carpeta del proyecto:
cd Sistema de almacen de productos

3. Instalar dependencias:
pip install -r requirements.txt

4. Ejecutar el programa:
python main.py


Tecnologias:
- JAVA



Autor: 
Mauricio Rocha  
Ingeniero Químico | Desarrollador en formación  




