# Vanilla Coffee - Sistema de Gestión de Cafetería ☕

## Descripción del Proyecto

**Vanilla Coffee** es una aplicación de escritorio desarrollada en Java que simula un sistema completo de gestión para una cafetería. El sistema permite administrar clientes en una cola de atención, gestionar inventario de productos y generar facturas de compra.

## Características Principales

- **Gestión de Clientes**: Sistema de cola (Queue) para organizar y atender clientes
- **Gestión de Productos**: Inventario dinámico con múltiples productos de cafetería
- **Sistema de Facturación**: Generación de facturas con cálculo automático de totales
- **Interfaz Gráfica Intuitiva**: Ventanas personalizadas con fondos temáticos
- **Gestión de Inventario**: Control automático de stock y eliminación de productos agotados
- **Exportación de Facturas**: Guardar recibos en formato de texto

## Arquitectura del Proyecto

El proyecto sigue el patrón de diseño **MVC (Modelo-Vista-Controlador)**:

```
src/
├── controlador/
│   └── Principal.java          # Clase principal de ejecución
├── modelo/
│   ├── Cliente.java            # Clase que representa un cliente
│   ├── ColaCliente.java        # Cola para gestión de clientes (Queue)
│   ├── Producto.java           # Clase que representa un producto
│   ├── ListaProducto.java      # Lista enlazada para productos
│   ├── Nodo.java               # Nodo genérico para estructuras de datos
│   └── Excepcion.java          # Manejo de excepciones personalizadas
└── vista/
    ├── VentanaInicio.java      # Ventana de bienvenida
    ├── VentanaClientes.java    # Gestión de clientes
    ├── VentanaProductos.java   # Catálogo y compra de productos
    └── VentanaAgradecimiento.java  # Pantalla de despedida
```

##  Tecnologías Utilizadas

- **Java SE**: Lenguaje de programación principal
- **Swing**: Framework para interfaz gráfica de usuario (GUI)
- **NetBeans**: IDE de desarrollo
- **Estructuras de Datos Personalizadas**:
  - Cola (Queue) para clientes
  - Lista enlazada simple para productos

##  Productos Disponibles

El sistema incluye los siguientes productos predefinidos:

| Producto | Precio | Cantidad Inicial |
|----------|--------|------------------|
| Frapuccino | $5,000 | 5 unidades |
| Café | $3,000 | 14 unidades |
| Cruasán | $3,000 | 23 unidades |
| Combo Tamal | $8,000 | 25 unidades |
| Tinto | $1,000 | 60 unidades |
| Combo Caldo de Costilla | $12,000 | 10 unidades |

##  Instalación y Ejecución

### Requisitos Previos

- Java Development Kit (JDK) 8 o superior
- NetBeans IDE (recomendado) o cualquier IDE compatible con proyectos Java

### Pasos para Ejecutar

1. **Clonar o descargar el proyecto**
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   ```

2. **Abrir en NetBeans**
   - Abrir NetBeans IDE
   - File → Open Project
   - Seleccionar la carpeta del proyecto

3. **Compilar el proyecto**
   - Click derecho en el proyecto → Build

4. **Ejecutar la aplicación**
   - Click derecho en el proyecto → Run
   - O ejecutar directamente: `controlador.Principal.java`

### Ejecución desde Terminal

```bash
# Compilar
javac -d build/classes src/**/*.java

# Ejecutar
java -cp build/classes controlador.Principal
```

## Manual de Uso

### 1. Ventana de Inicio
- Pantalla de bienvenida del sistema
- Opciones: **CONTINUAR** o **CERRAR**

### 2. Ventana de Clientes
- **Agregar Cliente**: Ingresar nombre e identificación
- **Guardar**: Añadir cliente a la cola de atención
- **Eliminar**: Quitar el primer cliente de la cola (FIFO)
- **Avanzar**: Pasar a la ventana de productos
- La tabla muestra todos los clientes en espera

### 3. Ventana de Productos
- **Seleccionar Productos**: Check box para cada producto
- **Agregar/Restar**: Botones para ajustar cantidad de cada producto
- **Visualización en Tiempo Real**: 
  - Stock disponible
  - Precio unitario
  - Cantidad seleccionada
- **Tabla de Factura**: Muestra productos seleccionados y total
- **Generar Recibo**: Crear y guardar factura en archivo .txt
- **Salir**: Volver a la pantalla de clientes

### 4. Ventana de Agradecimiento
- Mensaje de despedida
- Opción para volver al inicio o cerrar

## 🔧 Funcionalidades Técnicas

### Estructuras de Datos Implementadas

#### Cola de Clientes (ColaCliente)
```java
- enqueue(Cliente): Agregar cliente al final de la cola
- dequeue(): Eliminar y retornar el primer cliente
- imprimir(): Mostrar todos los clientes en cola
- getTamanno(): Obtener cantidad de clientes
```

#### Lista de Productos (ListaProducto)
```java
- insertar(Producto): Agregar producto a la lista
- eliminar(posicion): Eliminar producto en posición específica
- eliminarCero(): Eliminar productos sin stock
- valorTotal(): Calcular precio total de la lista
- imprimir(): Mostrar todos los productos
```

### Validaciones Implementadas

-  Campos vacíos en formularios
-  Control de inventario (no permitir cantidades negativas)
- Eliminación automática de productos sin stock
-  Validación de cliente antes de comprar

## Diagrama de Flujo

```
Inicio → Ventana Inicio → Ventana Clientes
                              ↓
                      Agregar Clientes
                              ↓
                    Ventana Productos
                              ↓
                   Seleccionar Productos
                              ↓
                    Generar Factura
                              ↓
                   Ventana Agradecimiento
                              ↓
                          Fin/Reinicio
```

## Características de la Interfaz

- **Fondos Personalizados**: Imágenes temáticas de cafetería
- **Diseño Responsivo**: Ventanas centradas automáticamente
- **Colores Corporativos**: Paleta de colores cálidos y acogedores
- **Feedback Visual**: Mensajes de error y confirmación
- **Tablas Dinámicas**: Actualización en tiempo real

## Modelo de Datos

### Clase Cliente
```java
- nombre: String
- id: String
```

### Clase Producto
```java
- nombre: String
- precio: int
- cantidad: int
- categoria: String (opcional)
```

### Clase Nodo
Nodo genérico que puede almacenar:
- Un producto (para ListaProducto)
- Un cliente (para ColaCliente)

## Manejo de Errores

El sistema incluye la clase `Excepcion.java` para el manejo personalizado de errores, aunque la mayoría de validaciones se realizan directamente en las vistas.

## Exportación de Facturas

Las facturas generadas incluyen:
- Fecha y hora de la compra
- Datos del cliente
- Lista detallada de productos
- Cantidad y precio por producto
- Total a pagar

Formato de exportación: `.txt`
