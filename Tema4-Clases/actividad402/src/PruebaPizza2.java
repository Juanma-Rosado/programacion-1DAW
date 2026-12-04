import prog.unidad04.actividad402.ejercicio02.Pizza;

/**
 * Prueba la clase Pizza
 */
void main() {

  // Cabecera
  IO.println("PROGRAMA DE PRUEBA DE PIZZAS 3");

  // Creamos dos pizzas distintas
  Pizza pizza1 = new Pizza("mediana", "margarita");
  Pizza pizza2 = new Pizza("familiar", "funghi");

  // Intentamos crear pizzas con valores erróneos y debe imprimir errores
  Pizza pizzaErronea1 = new Pizza("grande", "margarita");
  Pizza pizzaErronea2 = new Pizza("mediana", "barbacoa");

  // Servimos la segunda pizza
  pizza2.sirve();

  // Creamos otra pizza mas
  Pizza pizza3 = new Pizza("mediana", "cuatro quesos");

  // Imprimimos las pizzas, incluyendo el coste
  IO.println("Pizza 1. " + pizza1 + ", Coste: " + pizza1.coste());
  IO.println("Pizza 2. " + pizza2 + ", Coste: " + pizza2.coste());
  IO.println("Pizza 3. " + pizza3 + ", Coste: " + pizza3.coste());

  // Servimos la segunda pizza (otra vez). Debe mostrar mensaje
  pizza2.sirve();

  // Mostramos el número de pizzas creadas y servidas
  IO.println("Número de pizzas creadas: " + Pizza.getPizzasCreadas());
  IO.println("Número de pizzas servidas: " + Pizza.getPizzasServidas());
}
