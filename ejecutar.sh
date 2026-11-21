#!/usr/bin/env bash
# Ejecuta un programa del repositorio añadiendo automáticamente las librerías
# de la carpeta lib/ del proyecto al classpath.
#
# Uso:
#   ./ejecutar.sh Tema1-Fundamentos/HolaMundo/src/HolaMundo.java
#   ./ejecutar.sh Tema2-Objetos-y-Clases/actividad204a
#     (si se indica una carpeta y solo hay un programa, se ejecuta ese;
#      si hay varios, se muestra la lista)
set -euo pipefail

if [ $# -ne 1 ]; then
  echo "Uso: $0 <archivo.java | carpeta de proyecto>" >&2
  exit 1
fi

ruta="$1"

if [ -d "$ruta" ]; then
  mapfile -t programas < <(grep -rlE '^\s*(public\s+)?(static\s+)?void\s+main\s*\(' --include='*.java' "$ruta" || true)
  if [ "${#programas[@]}" -eq 1 ]; then
    ruta="${programas[0]}"
  else
    echo "Programas disponibles en $ruta:"
    printf '  %s\n' "${programas[@]}"
    exit 1
  fi
fi

# Busca la carpeta del proyecto (la que contiene src/)
proyecto="$(dirname "$ruta")"
while [ "$proyecto" != "/" ] && [ "$proyecto" != "." ] && [ ! -d "$proyecto/src" ]; do
  proyecto="$(dirname "$proyecto")"
done

cp=""
if [ -d "$proyecto/lib" ]; then
  for j in "$proyecto"/lib/*.jar; do
    [ -e "$j" ] && cp="${cp:+$cp:}$j"
  done
fi

if [ -n "$cp" ]; then
  exec java -cp "$cp" "$ruta"
else
  exec java "$ruta"
fi
