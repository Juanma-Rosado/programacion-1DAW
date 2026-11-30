
// Importamos la clase
import prog.unidad04.atributos.ejercicio06.Fraccion;

void main() {
  // Imprimimos la cabecera
  IO.println("PROGRAMA DE MANEJO DE FRACCIONES");

  // Solicitamos la cantidad de fracciones a crear
  boolean correcto = false;
  int cantidadFracciones = 0;
  while (!correcto) {
    try {
      cantidadFracciones = Integer.parseInt(IO.readln("Introduzca la cantidad de fracciones a crear (1 o más): "));
      if (cantidadFracciones >= 1) {
        correcto = true;
      } else {
        IO.println("Error. La cantidad tiene que ser igual o superior a 1.");
      }
    } catch (NumberFormatException e) {
      IO.println("Error. Introduce un número de fracciones a crear válido.");
    }
  }

  // Bucle for para recorrer cada fracción a crear e instanciación
  for (int i = 1; i <= cantidadFracciones; i++) {
    // Instanciamos la clase
    Fraccion fraccion = new Fraccion();

    // Solicitamos el numerador de la fracción
    correcto = false;
    while (!correcto) {
      try {
        fraccion.numerador = Integer.parseInt(IO.readln("Introduce el numerador de la fracción " + i + ": "));
        correcto = true;
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce un numerador válido.");
      }
    }

    // Solicitamos el denominador de la fracción
    correcto = false;
    while (!correcto) {
      try {
        fraccion.denominador = Integer.parseInt(IO.readln("Introduce el denominador de la fracción " + i + ": "));
        if (fraccion.denominador == 0) {
          IO.println("Error. El denominador no puede ser igual a 0.");
        } else {
          correcto = true;
        }
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce un denominador válido.");
      }
    }

    // Imprimimos los resultados
    IO.println("Datos de la Fraccion " + i);
    IO.println("Numerador: " + fraccion.numerador);
    IO.println("Denominador: " + fraccion.denominador);
  }
}