Algoritmo GeneradorPiramideAsteriscos
    Definir a, b, c, n Como Entero;
    Escribir "--- PIRAMIDE DE ASTERISCOS INVERTIDA ---";
    Escribir "Escribe el tamano de la piramide:";
    Leer n;
    
    Para a = n Hasta 1 Con Paso -1 Hacer
        Para b = 1 Hasta a Con Paso 1 Hacer
            Escribir " " Sin Saltar;
        FinPara
        Para c = a Hasta n Con Paso 1 Hacer
            Escribir "* " Sin Saltar;
        FinPara
        Escribir "";
    FinPara
FinAlgoritmo
