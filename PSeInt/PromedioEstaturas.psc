Algoritmo PromedioEstaturas
    Definir numEstaturas, contador Como Entero;
    Definir estatura, suma, promedio Como Real;
    Escribir "--- PROMEDIO DE ESTATURAS ---";
    Escribir "Cuantas estaturas evaluaras?";
    Leer numEstaturas;
    
    suma = 0;
    Para contador = 1 Hasta numEstaturas Hacer
        Escribir "Ingresa estatura ", contador, ": ";
        Leer estatura;
        suma = suma + estatura;
    FinPara
    
    promedio = suma / numEstaturas;
    Escribir "-> El promedio es: ", promedio, " metros.";
FinAlgoritmo
