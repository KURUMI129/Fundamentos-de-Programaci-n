Algoritmo MayorDeNValores
    Definir totalValores, numMayor, iterador, numActual Como Entero;
    Escribir "--- ENCONTRAR MAYOR DE N VALORES ---";
    Escribir "Cuantos valores ingresaras?:";
    Leer totalValores;
    
    Escribir "Ingresa el primer valor:";
    Leer numMayor;
    
    iterador = totalValores - 1;
    Mientras iterador > 0 Hacer
        Escribir "Ingresa el siguiente valor:";
        Leer numActual;
        Si numActual > numMayor Entonces
            numMayor = numActual;
        FinSi
        iterador = iterador - 1;
    Fin Mientras
    
    Escribir "-> El valor mayor registrado es: ", numMayor;
FinAlgoritmo
