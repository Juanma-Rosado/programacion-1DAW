import prog.unidad04.atributos.ejercicio03.Lavadora;

void main() {
  // Constantes
  final String COLOR_BLANCO = "blanco";
  final String COLOR_NEGRO = "negro";
  final String COLOR_ROJO = "rojo";
  final String COLOR_AZUL = "azul";
  final String COLOR_GRIS = "gris";

  // Imprimimos la cabecera
  IO.println("PROGRAMA DE MANEJO DE LAVADORAS");

  // Solicitamos el número de lavadoras a crear
  boolean correcto = false;
  int cantidadLavadoras = 0;
  while (!correcto) {
    try {
      cantidadLavadoras = Integer.parseInt(IO.readln("Introduzca la cantidad de lavadoras a crear (1 o más): "));
      if (cantidadLavadoras >= 1) {
        correcto = true;
      } else {
        IO.println("Error. Introduce un número igual o mayor a 1.");
      }
    } catch (NumberFormatException e) {
      IO.println("Error. Introduce un número válido.");
    }
  }

  // Bucle for con las lavadoras
  for (int i = 1; i <= cantidadLavadoras; i++) {
    // Creamos la lavadora
    Lavadora lavadora = new Lavadora();

    // Imprimimos la cabecera de la lavadora
    IO.println("Introduce los datos de la lavadora " + i);

    // Solicitamos el precio base de la lavadora
    correcto = false;
    while (!correcto) {
      try {
        lavadora.precioBase = Double.parseDouble(IO.readln("Introduce el precio base de la lavadora: "));
        if (lavadora.precioBase > 0) {
          correcto = true;
        } else {
          IO.println("Error. Introduce un precio superior a 0.");
        }
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce un precio válido.");
      }
    }

    // Solicitamos el color de la lavadora
    correcto = false;
    while (!correcto) {
      lavadora.color = IO.readln("Introduce el color de la lavadora (debe ser uno de: blanco, negro, rojo, azul, gris): ");
      if (lavadora.color.equalsIgnoreCase(COLOR_BLANCO) || lavadora.color.equalsIgnoreCase(COLOR_NEGRO) || lavadora.color.equalsIgnoreCase(COLOR_ROJO) || lavadora.color.equalsIgnoreCase(COLOR_AZUL)
          || lavadora.color.equalsIgnoreCase(COLOR_GRIS)) {
        // Guardamos el color siempre en minúscula
        lavadora.color = lavadora.color.toLowerCase();
        correcto = true;
      } else {
        IO.println("Error. Introduce un color válido (debe ser uno de: blanco, negro, rojo, azul, gris)");
      }
    }

    // Solicitamos la calificación energética de la lavadora
    correcto = false;
    while (!correcto) {
      String calificacion = IO.readln("Introduce la calificación energética de la lavadora (debe ser una letra mayúscula entre la A y la F, ambas incluidas): ").toUpperCase();
      // Exactamente una letra y dentro del rango A-F
      if (calificacion.length() == 1 && calificacion.charAt(0) >= 'A' && calificacion.charAt(0) <= 'F') {
        lavadora.calificacionEnergetica = calificacion.charAt(0);
        correcto = true;
      } else {
        IO.println("Error. La calificación debe ser una única letra entre la A y la F.");
      }
    }

    // Solicitamos el peso de la lavadora
    correcto = false;
    while (!correcto) {
      try {
        lavadora.peso = Double.parseDouble(IO.readln("Introduce el peso de la lavadora (en kilogramos. Debe ser mayor que cero): "));
        if (lavadora.peso > 0) {
          correcto = true;
        } else {
          IO.println("Error. Introduce un peso superior a 0.");
        }
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce un peso válido.");
      }
    }

    // Solicitamos la carga máxima de la lavadora
    correcto = false;
    while (!correcto) {
      try {
        lavadora.cargaMaxima = Double.parseDouble(IO.readln("Introduce la carga máxima de la lavadora (en kilogramos. Debe ser mayor que cero): "));
        if (lavadora.cargaMaxima > 0) {
          correcto = true;
        } else {
          IO.println("Error. Introduce una carga máxima superior a 0.");
        }
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce una carga máxima válida.");
      }
    }

    // Imprimimos los resultados
    IO.println("Datos de la lavadora " + i);
    IO.println("Precio base: " + lavadora.precioBase);
    IO.println("Color: " + lavadora.color);
    IO.println("Calificación Energética: " + lavadora.calificacionEnergetica);
    IO.println("Peso: " + lavadora.peso);
    IO.println("Carga Máxima: " + lavadora.cargaMaxima);
  }
}