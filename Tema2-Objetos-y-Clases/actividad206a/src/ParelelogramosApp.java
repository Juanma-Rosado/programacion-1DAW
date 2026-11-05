import java.util.Random;

import programacion.bloque02.figuras.Paralelogramo;

void main() {
  // Imprimimos la cabecera
  IO.println("EXAMEN DE Juanma Rosado. PROPIEDADES DE LOS PARALELOGRAMOS");
  
  // Solicitamos la longitud del lado horizontal de un paralelogramo
  double longitudHorizontalParalelogramo = Double.parseDouble(IO.readln("Introduzca la longitud de los lados horizontales: "));
  
  // Solicitamos el límite mínimo y máximo
  double intervaloMinimo = Double.parseDouble(IO.readln("Introduzca el límite mínimo de los posibles valores de la longitud del lado vertical: "));
  double intervaloMaximo = Double.parseDouble(IO.readln("Introduzca ahora el límite maximo de los posibles valores de la longitud del lado vertical: "));
  
  // Calculamos la longitud del lado vertical
  Random aleatorio = new Random();
  double longitudVerticalParalelogramo = aleatorio.nextDouble(intervaloMinimo, intervaloMaximo);
  
  // Imprimimos la longitud del lado vertical
  IO.println("La longitud del lado vertical obtenida al azar es de: " + longitudVerticalParalelogramo);
  
  // Calculamos el area y perimetro y imprimimos
  Paralelogramo paralelogramo = new Paralelogramo(longitudHorizontalParalelogramo, longitudVerticalParalelogramo);
  String resultadoAreaYPerimetro = paralelogramo.getAreaPerimetro();
  int separador = resultadoAreaYPerimetro.indexOf(";");
  String area = resultadoAreaYPerimetro.substring(0, separador);
  String perimetro = resultadoAreaYPerimetro.substring(separador + 1); 
  IO.println("El área del paralelogramo vale " + area + " y el perimetro vale " + perimetro);

  // Solicitamos un valor real de escala
  double ampliacion = Double.parseDouble(IO.readln("Introduzca el factor real positivo por el que quiere ampliar\r\n"
      + "(mayor que 1) o reducir (menor que 1) el paralelogramo: "));
  
  // Ampliamos el paralelogramo
  paralelogramo.escala(ampliacion);
  
  // Calculamos el area y perimetro del paralelogramo ampliado y imprimimos
  String resultadoAreaYPerimetroAmpliado = paralelogramo.getAreaPerimetro();
  int separadorAmpliado = resultadoAreaYPerimetroAmpliado.indexOf(";");
  String areaAmpliado = resultadoAreaYPerimetroAmpliado.substring(0, separadorAmpliado);
  String perimetroAmpliado = resultadoAreaYPerimetroAmpliado.substring(separadorAmpliado + 1); 
  IO.println("Depués del escalado, el área del paralelogramo vale ahora " + areaAmpliado + " y el perimetro " + perimetroAmpliado);
  
  // Calculamos la suma del area y perimetro y la mostramos por pantalla 
  double areaAmpliadoDouble = Double.parseDouble(areaAmpliado);
  double perimetroAmpliadoDouble = Double.parseDouble(perimetroAmpliado);
  
  double sumaAreaYPerimetro = areaAmpliadoDouble + perimetroAmpliadoDouble;
  IO.println("La suma del área y el perímetro es " + sumaAreaYPerimetro);
  
}