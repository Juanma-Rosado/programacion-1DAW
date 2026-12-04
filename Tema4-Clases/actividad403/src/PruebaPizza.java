import prog.unidad04.actividad403.ejercicio01.Pizza;
import prog.unidad04.actividad403.ejercicio01.PizzaAlreadyServedException;

/**
 * Prueba la clase Pizza
 */
void main() {

  // Cabecera
  IO.println("PROGRAMA DE PRUEBA DE PIZZAS 2");

  // Creamos dos pizzas distintas
  Pizza pizza1 = new Pizza("mediana", "margarita");
  Pizza pizza2 = new Pizza("familiar", "funghi");

  // Intentamos crear pizzas con valores erróneos y debe lanzar excepciones
  try {
    Pizza pizzaErronea1 = new Pizza("grande", "margarita");
    IO.println("Error. Se ha creado una pizza con valores erróneos");
  } catch (IllegalArgumentException e) {
    IO.println("Se ha intentando crear una pizza con valores erróneos y ha fallado con el error: \"" +  e.getMessage() + "\"");
  }
  try {
    Pizza pizzaErronea2 = new Pizza("mediana", "barbacoa");
    IO.println("Error. Se ha creado una pizza con valores erróneos");
  } catch (IllegalArgumentException e) {
    IO.println("Se ha intentando crear una pizza con valores erróneos y ha fallado con el error: \"" + e.getMessage() + "\"");
  }

  // Servimos la segunda pizza. Puede pero no debería lanzar una excepcion
  try {
    pizza2.sirve();
    IO.println("La pizza se sirvió con éxito");
  } catch (PizzaAlreadyServedException e) {
    IO.println("Error. La pizza no debía estar servida aun");
  }

  // Creamos otra pizza mas
  Pizza pizza3 = new Pizza("mediana", "cuatro quesos");

  // Imprimimos las pizzas
  IO.println("Pizza 1. " + pizza1);
  IO.println("Pizza 2. " + pizza2);
  IO.println("Pizza 3. " + pizza3);

  // Servimos la segunda pizza (otra vez). Debe producir una excepcion
  try {
    pizza2.sirve();
    IO.println("Error. La pizza se sirvió dos veces");
  } catch (PizzaAlreadyServedException e) {
    IO.println("Ok. La pizza ya se había servido y ha fallado al hacerlo otra vez");
  }

  // Mostramos el número de pizzas creadas y servidas
  IO.println("Número de pizzas creadas: " + Pizza.getPizzasCreadas());
  IO.println("Número de pizzas servidas: " + Pizza.getPizzasServidas());
}
