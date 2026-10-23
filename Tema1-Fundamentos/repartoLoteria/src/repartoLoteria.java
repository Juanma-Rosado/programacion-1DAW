void main() {
  // Creo las constantes
  final int CONVERSION_PORCENTAJE = 100;
  final int UMBRAL_REPARTO_ALTO = 1000;
  final double PORCENTAJE_BOTE_GRANDE = 0.02;
  final int AMIGOS_BOTE_GRANDE = 4;
  
  // Imrpimo la cabecera
  IO.println("EJERCICIO 2 DE Juanma Rosado. REPARTO DE PREMIO");
  IO.println();
  
  
  // Pedimos el premio bruto total (€ con decimales)
  double premioBrutoTotal = Double.parseDouble(IO.readln("Introduce el premio bruto (euros): "));
  
  // Pedimos el porcentaje de retención de Hacienda (con decimales)
  double porcentajeRetencion = Double.parseDouble(IO.readln("Introduce el porcentaje de retención (%): "));
  
  // Pedimos el número de amigos
  int numeroAmigos = Integer.parseInt(IO.readln("Introduce el número de amigos: "));
  
  // Pedimos el gasto común del grupo (€) (Se descuenta antes de repartir)
  double gastoComun = Double.parseDouble(IO.readln("Introduce el gasto común (euros): "));
  
  //--------------------------------------------------------------------------------------------------------------------
  
  // Calculamos la retención de Hacienda (€)
  double retencionHacienda = premioBrutoTotal * (porcentajeRetencion / CONVERSION_PORCENTAJE);
  
  // Calculamos el premio neto (bruto - retención - gasto común)
  double premioNeto = premioBrutoTotal - retencionHacienda - gastoComun;
  
  // Calculamos lo que recibe cada amigo (entero)
  int premioRepartido = (int) (premioNeto / numeroAmigos);
  
  // Euros que sobran para el bote (Neto - Repartido) (decimales)
  double bote = premioNeto - (premioRepartido * numeroAmigos);
  
  // Calculamos el % del premio bruto que recibe cada amigo
  double porcentajePremioBrutoRecibido = (premioRepartido / premioBrutoTotal) * CONVERSION_PORCENTAJE;
  
  // true/false: ¿cada amigo recibe más de 1000 € enteros?
  boolean repartoAlto = premioRepartido > UMBRAL_REPARTO_ALTO;
  
  // true/false: ¿el bote es “grande”? (sobra más del 2 % del premio neto y hay más de 4 amigos)
  boolean boteGrande = (bote > (premioNeto * PORCENTAJE_BOTE_GRANDE)) && numeroAmigos > AMIGOS_BOTE_GRANDE;
  
  //---------------------------------------------------------------------------------------------------------------------
  
  // Imprimimos los resultados
  IO.println("""
      
      ==================================================
      RESULTADOS
      ==================================================
      """);
  IO.println("Retención de Hacienda: " + retencionHacienda + " euros");
  IO.println("Premio neto: " + premioNeto + " euros");
  IO.println("Euros enteros por amigo: " + premioRepartido + " euros");
  IO.println("Bote sobrante: " + bote + " euros");
  IO.println("Porcentaje del bruto por amigo: " + porcentajePremioBrutoRecibido + " %");
  IO.println("¿Recibe cada amigo más de 1000 euros?: " + repartoAlto);
  IO.println("¿Es un bote grande?: " + boteGrande);
  IO.println("FIN DEL PROGRAMA");
}