Algoritmo CalculoParImpar
    Definir numLimite, numActual, sumImpar, multPar Como Entero;
    Escribir "--- SUMA IMPAR / MULTIPLICACION PAR ---";
    Escribir "Escribe cuantos valores vas a ingresar:";
    Leer numLimite;
    
    sumImpar = 0;
    multPar = 1;
    
    Mientras numLimite > 0 Hacer
        Escribir "Escribe un valor:";
        Leer numActual;
        Si numActual MOD 2 == 0 Entonces
            multPar = multPar * numActual;
        SiNo
            sumImpar = sumImpar + numActual;
        FinSi
        numLimite = numLimite - 1;
    Fin Mientras
    
    Escribir "-> Suma de impares: ", sumImpar;
    Escribir "-> Multiplicacion de pares: ", multPar;
FinAlgoritmo
