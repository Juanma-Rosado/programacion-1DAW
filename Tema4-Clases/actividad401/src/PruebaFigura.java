
// Importamos las clases
import prog.unidad04.atributos.ejercicio04.Punto;
import prog.unidad04.atributos.ejercicio04.Triangulo;
import prog.unidad04.atributos.ejercicio04.Circulo;
import prog.unidad04.atributos.ejercicio04.Rectangulo;

void main() {
  // Imprimimos la cabecera
  IO.println("PROGRAMA DE MANEJO DE FIGURAS");

  // Solicitamos la cantidad de figuras a crear
  boolean correcto = false;
  int cantidadFiguras = 0;

  while (!correcto) {
    try {
      cantidadFiguras = Integer.parseInt(IO.readln("Introduzca la cantidad de figuras a crear (1 o más): "));
      if (cantidadFiguras >= 1) {
        correcto = true;
      } else {
        IO.println("Error. Introduce una cantidad igual o superior a 1.");
      }
    } catch (NumberFormatException e) {
      IO.println("Error. Introduce una cantidad de figuras a crear válida.");
    }
  }

  // Bucle for
  for (int i = 1; i <= cantidadFiguras; i++) {
    correcto = false;
    String figuraCrear = "";
    // Solicitamos que tipo de figura se quiere crear
    while (!correcto) {
      figuraCrear = IO.readln("¿Qué tipo de figura quieres crear? (t=triángulo, c=círculo, r=rectángulo): ").toLowerCase();
      if (figuraCrear.equals("t") || figuraCrear.equals("c") || figuraCrear.equals("r")) {
        correcto = true;
      } else {
        IO.println("Error. Debe introducir una figura válida (t=triángulo, c=círculo, r=rectángulo).");
      }
    }
    if (figuraCrear.equals("t")) {
      // Triángulo
      Triangulo triangulo = new Triangulo();
      triangulo.vertice1 = new Punto();
      triangulo.vertice2 = new Punto();
      triangulo.vertice3 = new Punto();

      // Coordenada X del primer vértice
      correcto = false;
      while (!correcto) {
        try {
          triangulo.vertice1.x = Double.parseDouble(IO.readln("Introduce la coordenada X del primer vértice del triángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Coordenada Y del primer vértice
      correcto = false;
      while (!correcto) {
        try {
          triangulo.vertice1.y = Double.parseDouble(IO.readln("Introduce la coordenada Y del primer vértice del triángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Coordenada X del segundo vértice
      correcto = false;
      while (!correcto) {
        try {
          triangulo.vertice2.x = Double.parseDouble(IO.readln("Introduce la coordenada X del segundo vértice del triángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Coordenada Y del segundo vértice
      correcto = false;
      while (!correcto) {
        try {
          triangulo.vertice2.y = Double.parseDouble(IO.readln("Introduce la coordenada Y del segundo vértice del triángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Coordenada X del tercer vértice
      correcto = false;
      while (!correcto) {
        try {
          triangulo.vertice3.x = Double.parseDouble(IO.readln("Introduce la coordenada X del tercer vértice del triángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Coordenada Y del tercer vértice
      correcto = false;
      while (!correcto) {
        try {
          triangulo.vertice3.y = Double.parseDouble(IO.readln("Introduce la coordenada Y del tercer vértice del triángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Imprimimos los resultados
      IO.println("Datos del triángulo");
      IO.println("Primer vértice: (" + triangulo.vertice1.x + ", " + triangulo.vertice1.y + ")");
      IO.println("Segundo vértice: (" + triangulo.vertice2.x + ", " + triangulo.vertice2.y + ")");
      IO.println("Tercer vértice: (" + triangulo.vertice3.x + ", " + triangulo.vertice3.y + ")");
    } else if (figuraCrear.equals("c")) {
      // Círculo
      Circulo circulo = new Circulo();
      circulo.centro = new Punto();

      // Coordenada X del centro
      correcto = false;
      while (!correcto) {
        try {
          circulo.centro.x = Double.parseDouble(IO.readln("Introduce la coordenada X del centro del círculo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Coordenada Y del centro
      correcto = false;
      while (!correcto) {
        try {
          circulo.centro.y = Double.parseDouble(IO.readln("Introduce la coordenada Y del centro del círculo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Radio del círculo
      correcto = false;
      while (!correcto) {
        try {
          circulo.radio = Double.parseDouble(IO.readln("Introduce la longitud del radio del círculo (debe ser mayor o igual a 0): "));
          if (circulo.radio >= 0) {
            correcto = true;
          } else {
            IO.println("Error. El radio debe ser igual o mayor a 0.");
          }
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce un radio válido.");
        }
      }

      // Imprimimos los datos del círculo
      IO.println("Datos del circulo");
      IO.println("Centro: (" + circulo.centro.x + ", " + circulo.centro.y + ")");
      IO.println("Radio del círculo: " + circulo.radio);
    } else {
      // Rectángulo
      Rectangulo rectangulo = new Rectangulo();
      rectangulo.esquina1 = new Punto();
      rectangulo.esquina2 = new Punto();

      // Coordenada X de la primera esquina
      correcto = false;
      while (!correcto) {
        try {
          rectangulo.esquina1.x = Double.parseDouble(IO.readln("Introduce la coordenada X de una esquina del rectángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Coordenada Y de la primera esquina
      correcto = false;
      while (!correcto) {
        try {
          rectangulo.esquina1.y = Double.parseDouble(IO.readln("Introduce la coordenada Y de la misma esquina del rectángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Coordenada X de la segunda esquina
      correcto = false;
      while (!correcto) {
        try {
          rectangulo.esquina2.x = Double.parseDouble(IO.readln("Introduce la coordenada X de la esquina opuesta del rectángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Coordenada Y de la segunda esquina
      correcto = false;
      while (!correcto) {
        try {
          rectangulo.esquina2.y = Double.parseDouble(IO.readln("Introduce la coordenada Y de la misma esquina del rectángulo: "));
          correcto = true;
        } catch (NumberFormatException e) {
          IO.println("Error. Introduce una coordenada válida.");
        }
      }

      // Imprimimos los resultados
      IO.println("Datos del rectángulo");
      IO.println("Primera esquina del rectángulo: (" + rectangulo.esquina1.x + ", " + rectangulo.esquina1.y + ")");
      IO.println("Segunda esquina del rectángulo: (" + rectangulo.esquina2.x + ", " + rectangulo.esquina2.y + ")");
    }
  }
}