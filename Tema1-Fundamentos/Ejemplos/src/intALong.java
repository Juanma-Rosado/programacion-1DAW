void main() {
  int datoEntero = 40000;
  long datoLong = 4_000_000_000L;
  
  datoEntero=(int)datoLong;
  IO.println(datoEntero);
  IO.println(datoLong);

}