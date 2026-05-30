Algoritmo MayorDeDosNumeros
    Definir numA, numB Como Entero;
    Escribir "--- MAYOR DE DOS NUMEROS ---";
    Repetir
        Escribir "Introduzca dos valores distintos:";
        Leer numA, numB;
    Hasta Que numA <> numB;
    
    Si numA > numB Entonces
        Escribir "-> ", numA, " es el mayor";
    SiNo
        Escribir "-> ", numB, " es el mayor";
    FinSi
FinAlgoritmo
