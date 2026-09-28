void main() {
  // 1. Declaramos la variable 'numero' y le asignamos el valor inicial de 1.
  int numero = 1;
  
  // Imprime: "Numero: 1"
  IO.println("Numero: " + numero);
  
  // Comentado: numero++ incrementaría en 1 el valor (equivaldría a 2).
  //numero++;
  
  // 2. Sumamos 1 al valor actual de numero (1 + 1) y lo reasignamos.
  // Ahora 'numero' pasa a valer 2.
  numero = numero + 1;
  
  // 3. Multiplicamos el valor actual por 3 usando el operador compuesto (*=).
  // Es equivalente a: numero = numero * 3; -> (2 * 3 = 6).
  // Ahora 'numero' pasa a valer 6.
  numero *= 3;
  
  // Comentado: restar 1 de forma tradicional (6 - 1 = 5).
  //numero = numero - 1;
  
  // Comentado: decrementar en 1 usando el operador de decremento (6 - 1 = 5).
  //numero--;
  
  // Imprime el valor final de la variable tras las operaciones activas.
  // Imprime: "Numero: 6"
  IO.println("Numero: " + numero);

  
}
