\# Analizador de Expresiones Aritméticas y Generador de Cuádruplos



Programa desarrollado en \*\*Java\*\* que permite ingresar expresiones aritméticas, respetar la precedencia de operadores y transformarlas en un orden estructurado para facilitar su evaluación o traducción en lenguajes de bajo nivel que no admiten expresiones complejas de forma directa, como \*\*Ensamblador\*\*.



\## Características

\- \*\*Parentización por jerarquía:\*\* Agrupa automáticamente subexpresiones según su prioridad (`( )`, `^`, `\*/`, `+-`, `=`).

\- \*\*Árbol binario de expresión:\*\* Construye el árbol a partir de la expresión parentizada y calcula los recorridos \*\*PreOrden\*\*, \*\*InOrden\*\* y \*\*PostOrden\*\*.

\- \*\*Generación de cuádruplos:\*\* Construye la tabla de operaciones intermedias (`N.`, `Op`, `Arg1`, `Arg2`, `Resultado`) con variables temporales (`T1`, `T2`, ...).

\- \*\*Exportación a archivo:\*\* Permite guardar los resultados y cuádruplos en un archivo de texto (`.txt`).



\## Tecnologías utilizadas

\- \*\*Java\*\* (Swing / `GridBagLayout` para la interfaz gráfica)

\## Como usar
Escribe una expresión aritmética o de asignación en el campo Expresión (por ejemplo, x = c * (d - h / k) * w ^ s).

Haz clic en Generar para ver:

    La expresión agrupada con paréntesis según la jerarquía de operadores en Con parentesis.

    Los recorridos PreOrden, InOrden y PostOrden del árbol binario de expresión.

    La tabla de cuádruplos generada con variables temporales (T1, T2, ...).

Si deseas conservar el resultado, haz clic en Guardar TXT para exportar la expresión, los recorridos y los cuádruplos a un archivo de texto.