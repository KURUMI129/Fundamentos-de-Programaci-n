Algoritmo ImpresorAsteriscosDiagonal
    Definir linea Como Cadena;
    Definir numLimet, contador Como Entero;
    
    linea = " ";
    Escribir "--- DIBUJO DE ESCALERA ASTERISCOS ---";
    Escribir "Ingrese cantidad de niveles:";
    Leer numLimet;
    
    Para contador = 1 Hasta numLimet Con Paso 1 Hacer
        linea = linea + "*";
        Escribir linea;
    FinPara
FinAlgoritmo
