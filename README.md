# Programación · 1º DAW

Ejercicios y prácticas en Java de la asignatura de Programación (1º de Desarrollo de Aplicaciones Web), organizados por temas.

## Requisitos

- **JDK 25** o superior. Los programas usan *compact source files* (`void main()` sin clase) y la clase `IO` (`IO.println`, `IO.readln`).

## Cómo ejecutar

### Con el script (recomendado)

Los scripts `ejecutar.ps1` (Windows) y `ejecutar.sh` (Linux/macOS) lanzan un programa y añaden solos las librerías de la carpeta `lib/` del proyecto, si las tiene.

```powershell
# Windows
.\ejecutar.ps1 Tema1-Fundamentos\HolaMundo\src\HolaMundo.java
.\ejecutar.ps1 Tema2-Objetos-y-Clases\actividad204a
```

```bash
# Linux / macOS
./ejecutar.sh Tema3-Estructuras-de-Control/actividad301/src/EsBisiestoApp.java
./ejecutar.sh Tema2-Objetos-y-Clases/Evaluacion
```

Si se indica la carpeta de un proyecto que solo tiene un programa, se ejecuta directamente. Si tiene varios, el script muestra la lista para elegir.

### Con `java` directamente

```bash
java Tema1-Fundamentos/HolaMundo/src/HolaMundo.java
java -cp Tema2-Objetos-y-Clases/actividad204a/lib/Actividad204a.jar Tema2-Objetos-y-Clases/actividad204a/src/actividad204a.java
```

### En Eclipse

Cada carpeta de proyecto incluye su `.project` y `.classpath`, con las librerías de `lib/` ya configuradas. Para abrirlos: *File → Import → General → Existing Projects into Workspace* y seleccionar la carpeta del repositorio.

## Contenido

### [Tema 1 · Fundamentos](Tema1-Fundamentos)
Tipos de datos, operadores, constantes y entrada/salida por consola.

| Proyecto | Descripción |
|---|---|
| [HolaMundo](Tema1-Fundamentos/HolaMundo) | Primer programa |
| [EjerciciosClase1](Tema1-Fundamentos/EjerciciosClase1) | Cálculo de expresiones aritméticas |
| [Ejemplos](Tema1-Fundamentos/Ejemplos) | Literales, conversiones de tipo y operadores |
| [ConversionTemperaturas](Tema1-Fundamentos/ConversionTemperaturas) | Conversión entre Celsius y Kelvin |
| [VolumenesSolidos](Tema1-Fundamentos/VolumenesSolidos) | Cálculo de volúmenes |
| [CalculadoraViaje](Tema1-Fundamentos/CalculadoraViaje) | Tiempos de viaje |
| [calculadoraDeCompra](Tema1-Fundamentos/calculadoraDeCompra) | Importe de una compra con IVA |
| [saludoPersonalizado](Tema1-Fundamentos/saludoPersonalizado) | Lectura de datos del usuario |
| [repartoLoteria](Tema1-Fundamentos/repartoLoteria) | Reparto de un premio de lotería |
| [actividad110](Tema1-Fundamentos/actividad110) | Relación de 30 ejercicios (`r01e01` – `r01e30`) |

### [Tema 2 · Objetos y clases](Tema2-Objetos-y-Clases)
Creación y uso de objetos, métodos, paquetes y la clase `String`.

| Proyecto | Descripción |
|---|---|
| [actividad203](Tema2-Objetos-y-Clases/actividad203) | Primeros objetos (`Persona`) |
| [actividad204a](Tema2-Objetos-y-Clases/actividad204a) | Cuenta corriente |
| [actividad204b](Tema2-Objetos-y-Clases/actividad204b) | Números complejos |
| [actividad204c](Tema2-Objetos-y-Clases/actividad204c) | Dibujo con un lápiz |
| [actividad205a](Tema2-Objetos-y-Clases/actividad205a) | Uso de clases de otros paquetes (`GranHermano`) |
| [actividad205b](Tema2-Objetos-y-Clases/actividad205b) | Fracciones |
| [actividad206](Tema2-Objetos-y-Clases/actividad206) | Navaja suiza de cadenas (`String`) |
| [actividad206a](Tema2-Objetos-y-Clases/actividad206a) | Paralelogramos |
| [actividad206b](Tema2-Objetos-y-Clases/actividad206b) | Trenes: cinemática y conversiones |
| [actividad206c](Tema2-Objetos-y-Clases/actividad206c) | Círculos |
| [Evaluacion](Tema2-Objetos-y-Clases/Evaluacion) | Evaluación de la unidad 2 |

> Varios proyectos del tema 2 usan librerías de clases (`.jar`) proporcionadas en clase (`Persona`, `CuentaCorriente`, `Lapiz`, `Fraccion`, `Circulo`…). Están en la carpeta `lib/` de cada proyecto y los scripts de ejecución las cargan solos.

### [Tema 3 · Estructuras de control](Tema3-Estructuras-de-Control)

| Proyecto | Descripción |
|---|---|
| [actividad301](Tema3-Estructuras-de-Control/actividad301) | Condicionales: IMC, ecuaciones de 2º grado, años bisiestos, préstamos, triángulos… (19 programas) |
| [actividad302](Tema3-Estructuras-de-Control/actividad302) | Bucles: primos, factorial, divisores, tablas de multiplicar… (14 programas) |
