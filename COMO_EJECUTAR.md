# Cómo Ejecutar el Sistema de Laboratorio

## Compilación

Primero, navega al directorio src y compila todos los archivos:

```bash
cd src
javac *.java
```

## Ejecución

### Opción 1: Interfaz Gráfica 

Para ejecutar el programa con interfaz gráfica (GUI):

```bash
java Principal
```

Esto abrirá una ventana con:
- Tabla de equipos
- Panel de detalles
- Búsqueda por ID o nombre
- Ordenamiento por consumo

### Opción 2: Modo Consola

Para ejecutar el programa en modo texto:

```bash
java Principal -consola
``'
Esto mostrará un menú interactivo en la terminal.

## Notas

- Por defecto, el programa inicia en modo GUI
- Puedes usar el argumento `-consola` para interfaz de texto


