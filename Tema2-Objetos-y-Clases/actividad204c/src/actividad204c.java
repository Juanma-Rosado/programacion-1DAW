void main() {
  // Instanciamos un lapiz
  Lapiz lapiz = new Lapiz();
  
  /* a) Un cuadrado de 20 puntos de lado cuya esquina
  superior izquierda esté en las coordenadas (0,0).
  --------------------------------------------------------------------------------------------------------------------
  -----------------------------------------CREAMOS EL CUADRADO--------------------------------------------------------
  --------------------------------------------------------------------------------------------------------------------*/
  
  
  // Bajamos el lapiz
  lapiz.baja();
  
  // Desplazamos el lapiz 20 puntos a la derecha
  lapiz.desplaza(20);
  
  // Giramos 90 grados
  lapiz.gira(90);
  
  // Desplazamos el lapiz 20 puntos abajo
  lapiz.desplaza(20);
  
  // Giramos 90 grados
  lapiz.gira(90);
  
  // Desplazamos el lapiz 20 puntos a la izquierda
  lapiz.desplaza(20);
  
  // Giramos 90 grados
  lapiz.gira(90);
  
  // Desplazamos el lapiz 20 puntos arriba
  lapiz.desplaza(20);
  
  // Giramos 90 grados
  lapiz.gira(90);
  
  // Subimos el lapiz
  lapiz.sube();
  
  
  
  
  
  /* b) Un triángulo equilatero, cuyo lado mida 30 puntos y cuyo vértice
     inferior izquierdo esté en las coordenadas (20,35).
  --------------------------------------------------------------------------------------------------------------------
  -----------------------------------------CREAMOS EL TRIÁNGULO--------------------------------------------------------
  --------------------------------------------------------------------------------------------------------------------*/
  
  // Creamos un punto
  Punto puntoVerticeIzquierdoTriangulo = new Punto(20, 35);
  
  // Muevo el lapiz al punto creado anteriormente
  lapiz.mueve(puntoVerticeIzquierdoTriangulo);
  
  // Bajamos el lapiz
  lapiz.baja();
  
  // Desplazamos el lapiz 30 puntos
  lapiz.desplaza(30);
  
  // Giramos el lapiz -120º
  lapiz.gira(-120);
  
  // Desplazamos el lapiz 30 puntos
  lapiz.desplaza(30);
  
  // Giramos el lapiz -120º
  lapiz.gira(-120);
  
  // Desplazamos el lapiz 30 puntos
  lapiz.desplaza(30);
  
  // Giramos el lapiz -120º
  lapiz.gira(-120);
  
  // Subimos el lapiz
  lapiz.sube();
  
  
  
  
  /* c) Un pentágono regular, de 20 puntos de lado y que tenga
     uno de sus vértices en la posición (25, 55).
  --------------------------------------------------------------------------------------------------------------------
  -----------------------------------------CREAMOS EL PENTAGONO--------------------------------------------------------
  --------------------------------------------------------------------------------------------------------------------*/
  
  // Creamos un punto
  Punto puntoPentagono = new Punto(25, 55);
  
  // Muevo el lapiz a ese punto
  lapiz.mueve(puntoPentagono);
  
  // Bajamos el lapiz
  lapiz.baja();
  
  // Desplazamos el lapiz
  lapiz.desplaza(20);
  
  // Giramos el lapiz 72º
  lapiz.gira(72);
  
  // Desplazamos el lapiz
  lapiz.desplaza(20);
  
  // Giramos el lapiz 72º
  lapiz.gira(72);
  
  // Desplazamos el lapiz
  lapiz.desplaza(20);
  
  // Giramos el lapiz 72º
  lapiz.gira(72);
  
  // Desplazamos el lapiz
  lapiz.desplaza(20);
  
  // Giramos el lapiz 72º
  lapiz.gira(72);
  
  // Desplazamos el lapiz
  lapiz.desplaza(20);
  
  // Giramos el lapiz 72º
  lapiz.gira(72);
  
  // Subimos el lapiz
  lapiz.sube();
  
  
/*---------------------------------------------------------------------------------------------------------------------
  -----------------------------------------COMPROBAMOS LOS TRAZOS--------------------------------------------------------
  ---------------------------------------------------------------------------------------------------------------------*/
  IO.println(lapiz.getNumTrazos());
}