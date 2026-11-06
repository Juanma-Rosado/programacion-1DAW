import prog.unidad02.fisica.Cinematica;
import prog.unidad02.medidas.Conversiones;
import java.time.LocalDate;

void main() {
  // Imprimimos la cabecerea
  IO.println("EXAMEN DE Juanma Rosado. CHOQUE DE TRENES");
  
  // Solicitamos la distancia entre ambos trenes (millas) y la velocidad (millas por hora)
  double distanciaMillas = Double.parseDouble(IO.readln("Introduzca la distancia entre las dos estaciones (en millas): "));
  double velocidadTren1MillasPorHora = Double.parseDouble(IO.readln("Introduzca la velocidad del primer tren (en millas por hora): "));
  double velocidadTren2MillasPorHora = Double.parseDouble(IO.readln("Introduzca la velocidad del segundo tren (en millas por hora): "));
  
  // Convertimos la distancia de millas a kilometros
  double distanciaKm = Conversiones.millasAKilometros(distanciaMillas);
  
  // Convertimos la velocidad de millas a kilometros por hora
  double velocidadTren1KmPorHora = Conversiones.millasAKilometros(velocidadTren1MillasPorHora);
  double velocidadTren2KmPorHora = Conversiones.millasAKilometros(velocidadTren2MillasPorHora);
  
  // Calculamos la distancia y tiempo de encuentro
  Cinematica cinematica = new Cinematica(velocidadTren1KmPorHora, velocidadTren2KmPorHora, distanciaKm);
  String distanciaYTiempoEncuentro = cinematica.distanciaYTiempoEncuentro();
  
  // Creamos las variables distancia y tiempo, para separar los datos de la cadena distanciaYTiempoEncuentro
  int separador = distanciaYTiempoEncuentro.indexOf(",");
  String distancia = distanciaYTiempoEncuentro.substring(1,separador);
  String tiempo = distanciaYTiempoEncuentro.substring(separador + 1, distanciaYTiempoEncuentro.length() - 1);
  
  //Obtiene un objeto LocalDate empleando now que devuelve el objeto con la fecha actual
  LocalDate fecha = LocalDate.now();
  
  // Extrae el dia, mes y año
  int dia = fecha.getDayOfMonth();
  int mes = fecha.getMonthValue();
  int ano = fecha.getYear();
  
  // Creamos la variable fechaHoy, que contiene la fecha de hoy bien formateada
  String fechaHoy = dia + "/" + mes + "/" + ano;
  
  
  IO.println("El choque se ha producido el dia " + fechaHoy + " a una distancia de " + distancia + " kilómetros de la estación de salida y a los " + tiempo + " segundos de la salida");
  
}