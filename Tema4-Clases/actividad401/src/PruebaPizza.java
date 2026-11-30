import prog.unidad04.atributos.ejercicio01.Pizza;

void main() {
  // Imprimimos la cabecera
  IO.println("PROGRAMA DE MANEJO DE PIZZAS");

  // Inicializamos las variables
  int numeroPizzas = 0;

  // Solicitamos la cantidad de pizzas a crear
  do {
    try {
      numeroPizzas = Integer.parseInt(IO.readln("Introduzca la cantidad de pizzas a crear (1 o mas): "));
      if (numeroPizzas < 1) {
        IO.println("La cantidad de pizzas a crear debe ser como mínimo 1");
      }
    } catch (NumberFormatException e) {
      IO.println("Error. Introduce un número válido");
    }
  } while (numeroPizzas < 1);

  // Instanciamos las pizzas
  for (int i = 1; i <= numeroPizzas; i++) {
    Pizza pizza = new Pizza();
    Pizza.numeroTotalPizzasCreadas++;

    // Solicitamos el tamaño hasta que sea mediana o familiar
    // La bandera se reinicia para cada pizza
    boolean correcto = false;
    while (!correcto) {
      pizza.tamano = IO.readln("Introduce el tamaño de la pizza " + i + " (mediana / familiar): ");
      if (pizza.tamano.equalsIgnoreCase("mediana") || pizza.tamano.equalsIgnoreCase("familiar")) {
        correcto = true;
      } else {
        IO.println("Error. Los tamaños aceptados son mediana y familiar.");
      }
    }
    // Solicitamos el tipo hasta que sea margarita, cuatro quesos o funghi
    // La bandera se reinicia para cada pizza
    correcto = false;
    while (!correcto) {
      pizza.tipo = IO.readln("Introduce el tipo de la pizza " + i + " (margarita / cuatro quesos / funghi): ");
      if (pizza.tipo.equalsIgnoreCase("margarita") || pizza.tipo.equalsIgnoreCase("cuatro quesos") || pizza.tipo.equalsIgnoreCase("funghi")) {
        correcto = true;
      } else {
        IO.println("Error. Los tipos aceptados son margarita, cuatro quesos y funghi");
      }
    }

    // Solicitamos si la pizza va a ser servida o no
    // La bandera se reinicia para cada pizza
    correcto = false;
    while (!correcto) {
      pizza.estado = IO.readln("¿Servir la pizza? (s/n): ");
      if (pizza.estado.equalsIgnoreCase("s") || pizza.estado.equalsIgnoreCase("si")) {
        pizza.estado = "servida";
        Pizza.numeroTotalPizzasServidas++;
        correcto = true;
      } else if (pizza.estado.equalsIgnoreCase("n") || pizza.estado.equalsIgnoreCase("no")) {
        pizza.estado = "pedida";
        correcto = true;
      } else {
        IO.println("Error. Responde con s/n por favor");
      }
    }

    // Imprimimos los resultados
    IO.println("Datos de la pizza " + i);
    IO.println("Tamaño: " + pizza.tamano);
    IO.println("Tipo: " + pizza.tipo);
    IO.println("Estado: " + pizza.estado);
    IO.println("Pizzas totales creadas: " + Pizza.numeroTotalPizzasCreadas);
    IO.println("Pizzas totales servidas: " + Pizza.numeroTotalPizzasServidas);
  }
}