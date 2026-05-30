Algoritmo ConversorBinario
    Definir num, memoriaBinaria, multiplicador Como Entero;
    Escribir "--- CONVERSOR DECIMAL A BINARIO ---";
    Repetir
        Escribir "Ingresa un numero entero positivo (Max. 255): ";
        Leer num;
    Hasta Que num <= 255 Y num >= 0;
    
    multiplicador = 1;
    memoriaBinaria = 0;
    Mientras num >= 1 Hacer
        Si num MOD 2 == 1 Entonces
            memoriaBinaria = memoriaBinaria + multiplicador;
        FinSi
        num = Trunc(num / 2);
        multiplicador = multiplicador * 10;
    Fin Mientras
    Escribir "-> Equivalente en binario: ", memoriaBinaria;
FinAlgoritmo
