import prog.unidad04.actividad402.ejercicio09.Fraccion;

/**
 * Prueba la clase Fraccion
 */
void main() {
  // Cabecera
  IO.println("PROGRAMA DE PRUEBA DE FRACCIONES");

  // Solicitamos al usuario los datos de dos fracciones y las creamos
  int numerador = Integer.parseInt(IO.readln("Introduzca el numerador de la primera fracción: "));
  int denominador = Integer.parseInt(IO.readln("Introduzca el denominador de la primera fracción (no debe ser cero): "));
  Fraccion fraccion1 = new Fraccion(numerador, denominador);

  numerador = Integer.parseInt(IO.readln("Introduzca el numerador de la segunda fracción: "));
  denominador = Integer.parseInt(IO.readln("Introduzca el denominador de la segunda fracción (no debe ser cero): "));
  Fraccion fraccion2 = new Fraccion(numerador, denominador);

  // Calculamos la suma, resta, producto y división
  Fraccion suma = fraccion1.suma(fraccion2);
  Fraccion resta = fraccion1.resta(fraccion2);
  Fraccion producto = fraccion1.multiplica(fraccion2);
  Fraccion division = fraccion1.divide(fraccion2);

  // Muestra las fracciones usando un método privado de esta clase
  IO.println("Los resultados de las operaciones son");
  IO.println("Suma: " + suma);
  IO.println("Resta: " + resta);
  IO.println("Producto: " + producto);
  IO.println("Division: " + division);

  // Simplificamos los resultados
  suma.simplifica();
  resta.simplifica();
  producto.simplifica();
  division.simplifica();

  // Y volvemos a imprimir los resultados ya simplificados
  IO.println("Los resultados simplificados de las operaciones son");
  IO.println("Suma: " + suma);
  IO.println("Resta: " + resta);
  IO.println("Producto: " + producto);
  IO.println("Division: " + division);
}
