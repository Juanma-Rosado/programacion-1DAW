import es.iesbelen.programacion.unidad02.actividad2051.GranHermano;

void main() {
  // a) Crea varios objetos distintos de la clase GranHermano.
  //    No importa el valor de la edad.
  
  GranHermano granHermano1 = new GranHermano(2);
  GranHermano granHermano2 = new GranHermano(4);
  GranHermano granHermano3 = new GranHermano(8);
  GranHermano granHermano4 = new GranHermano(16);
  
  
  // b) Muestra por pantalla el número de objetos creados obteniendo la información
  //    desde la clase GranHermano. Consulta la documentación si no sabes cómo.
  
  int numeroObjetosGranHermano = GranHermano.getNumeroObjetosCreados();
  IO.println("Número de objetos GranHermano creados: " + numeroObjetosGranHermano);
  
  
  // c) Repita los pasos a) y b)
  // Instanciamos más objetos GranHermano
  GranHermano granHermano5 = new GranHermano(2);
  GranHermano granHermano6 = new GranHermano(4);
  GranHermano granHermano7 = new GranHermano(8);
  GranHermano granHermano8 = new GranHermano(16);
  
  // Imprimimos el número de GranHermano creados
  numeroObjetosGranHermano = GranHermano.getNumeroObjetosCreados();
  IO.println("Número de objetos GranHermano creados: " + numeroObjetosGranHermano);
}