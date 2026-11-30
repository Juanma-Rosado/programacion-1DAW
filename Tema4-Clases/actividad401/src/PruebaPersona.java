
// Importamos la clase Persona
import prog.unidad04.atributos.ejercicio02.Persona;

void main() {
  // Imprimimos la cabecera
  IO.println("PROGRAMA DE MANEJO DE PERSONAS");

  // Solicitamos la cantidad de personas a crear
  // Inicializamos la bandera y variables
  boolean correcto = false;
  int cantidadPersonas = 0;

  while (!correcto) {
    try {
      cantidadPersonas = Integer.parseInt(IO.readln("Introduzca la cantidad de personas a crear (1 o más): "));
      if (cantidadPersonas >= 1) {
        correcto = true;
      } else {
        IO.println("Error. La cantidad debe ser 1 o más.");
      }
    } catch (NumberFormatException e) {
      IO.println("Error. Tipo de dato introducido no válido.");
    }
  }

  // Bucle for
  for (int i = 1; i <= cantidadPersonas; i++) {
    Persona persona = new Persona();

    // Imprimimos la cabecera de los datos
    IO.println("Introduce los datos de la persona " + i);

    // Solicitamos el nombre de la persona
    correcto = false;
    while (!correcto) {
      persona.nombre = IO.readln("Introduce el nombre de la persona: ");
      // Comprobamos que no esté vacío ni solo con espacios
      if (persona.nombre.isBlank()) {
        IO.println("Error. El nombre no puede estar vacío.");
      } else {
        // Primera letra en mayúscula y el resto en minúscula
        persona.nombre = persona.nombre.substring(0, 1).toUpperCase() + persona.nombre.substring(1).toLowerCase();
        correcto = true;
      }
    }

    // Solicitamos la edad de la persona
    correcto = false;
    while (!correcto) {
      try {
        persona.edad = Integer.parseInt(IO.readln("Introduce la edad de la persona (debe ser mayor o igual a cero): "));
        if (persona.edad < 0) {
          IO.println("Error. La edad debe ser mayor o igual a cero.");
        } else {
          correcto = true;
        }
      } catch (NumberFormatException e) {
        IO.println("Introduce una edad válida.");
      }
    }

    // Solicitamos el DNI de la persona
    correcto = false;
    while (!correcto) {
      persona.dni = IO.readln("Introduce el DNI de la persona (debe constar de 8 números y una letra): ");

      // Versión con expresión regular (comentada: no se ha visto en los apuntes).
      // El patrón [0-9]{8}[A-Za-z] significa "8 dígitos seguidos de 1 letra",
      // y matches comprueba que TODO el texto cumpla el patrón.
      // if (persona.dni.matches("[0-9]{8}[A-Za-z]")) {
      // correcto = true;
      // } else {
      // IO.println("Error. Introduce un DNI válido.");
      // }

      // Versión con lo visto en los apuntes: length, charAt y rangos de char.
      // Primero la longitud: si no son 9 caracteres, no se mira nada más
      boolean dniValido = persona.dni.length() == 9;
      if (dniValido) {
        // Los 8 primeros caracteres deben ser dígitos
        for (int j = 0; j < 8; j++) {
          char caracter = persona.dni.charAt(j);
          if (caracter < '0' || caracter > '9') {
            dniValido = false;
          }
        }
        // El último carácter debe ser una letra (mayúscula o minúscula)
        char letra = persona.dni.charAt(8);
        if (!((letra >= 'A' && letra <= 'Z') || (letra >= 'a' && letra <= 'z'))) {
          dniValido = false;
        }
      }
      if (dniValido) {
        correcto = true;
      } else {
        IO.println("Error. Introduce un DNI válido (8 números y una letra).");
      }
    }

    // Solicitamos el sexo de la persona
    correcto = false;
    while (!correcto) {
      persona.sexo = IO.readln("Introduce el sexo de la persona (H = Hombre, M = Mujer): ");
      if (persona.sexo.equalsIgnoreCase("H") || persona.sexo.equalsIgnoreCase("M")) {
        correcto = true;
      } else {
        IO.println("Error. Introduce un sexo válido (H = Hombre, M = Mujer)");
      }
    }

    // Solicitamos el peso de la persona
    correcto = false;
    while (!correcto) {
      try {
        persona.peso = Double.parseDouble(IO.readln("Introduce el peso de la persona (en kilogramos. Debe ser mayor que cero): "));
        if (persona.peso > 0) {
          correcto = true;
        } else {
          IO.println("Error. El peso debe ser mayor que cero.");
        }
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce un número válido.");
      }
    }

    // Solicitamos la altura de la persona
    correcto = false;
    while (!correcto) {
      try {
        persona.altura = Double.parseDouble(IO.readln("Introduce la altura de la persona (en metros. Debe ser mayor que cero): "));
        if (persona.altura > 0) {
          correcto = true;
        } else {
          IO.println("Error. La altura debe ser mayor que cero.");
        }
      } catch (NumberFormatException e) {
        IO.println("Error. Introduce un número válido.");
      }
    }

    // Imprimimos los resultados
    IO.println("Datos de la persona " + i);
    IO.println("Nombre: " + persona.nombre);
    IO.println("Edad: " + persona.edad);
    IO.println("DNI: " + persona.dni);
    IO.println("Sexo: " + persona.sexo.toUpperCase());
    IO.println("Peso: " + persona.peso);
    IO.println("Altura: " + persona.altura);
  }
}