SmartComedor - Proyecto comedores populares (versión expandida)

Estructura:
- src/com/comedores/model : clases del dominio (Beneficiario, Insumo, Reserva, MenuSemanal)
- src/com/comedores/service : lógica y persistencia simple en archivos (CSV/JSON)
- src/com/comedores/ui : interfaz Swing

Cómo compilar y ejecutar desde consola (Linux/Mac/Windows con JDK instalado):

1) Compilar:
Windows PowerShell:
Get-ChildItem -Path .\src -Recurse -Filter *.java | ForEach-Object { javac -d out ($_.FullName) }
Linux/macOS:
javac -d out $(find src -name "*.java")

2) Ejecutar:
java -cp out com.comedores.ui.Main

Datos persistentes:
Los archivos se guardan en: $HOME/comedores_data/ (beneficiarios.csv, insumos.csv, reservas.csv, menus.json)

Notas:
- Interfaz con pestañas: Beneficiarios, Insumos, Reservas, Menús.
- Export/Import JSON para menús y guardado en CSV para otros datos.
- Validaciones básicas incluidas (dni único, no doble reserva, capacidad simple).
