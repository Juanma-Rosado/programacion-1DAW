import prog.unidad04.actividad403.ejercicio08.Fraccion;

/**
 * Prueba la clase Fraccion
 */
void main() {
  // Cabecera
  IO.println("PROGRAMA DE PRUEBA DE FRACCIONES");

  // Solicitamos al usuario los datos de dos fracciones y las creamos
  // Las creamos aqui y las iniciamos a null porque hay que usarlas en este bloque
  Fraccion fraccion1 = null;
  Fraccion fraccion2 = null;
  try {
    int numerador = Integer.parseInt(IO.readln("Introduzca el numerador de la primera fracción: "));
    int denominador = Integer.parseInt(IO.readln("Introduzca el denominador de la primera fracción (no debe ser cero): "));
    fraccion1 = new Fraccion(numerador, denominador);

    numerador = Integer.parseInt(IO.readln("Introduzca el numerador de la segunda fracción: "));
    denominador = Integer.parseInt(IO.readln("Introduzca el denominador de la segunda fracción (no debe ser cero): "));
    fraccion2 = new Fraccion(numerador, denominador);
  } catch (NumberFormatException e) {
    // Numero introducido no correcto
    IO.println("Error. Número introducido no correcto. Terminando");
    return;
  } catch (IllegalArgumentException e) {
    IO.println("Error. El denominador de una fracción no puede ser cero. Terminando");
    return;
  }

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
