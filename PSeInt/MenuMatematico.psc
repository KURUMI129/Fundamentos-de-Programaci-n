Algoritmo MenuMatematico
    Funcion calculoFactorial()
        Definir num, contador, res Como Entero;
        Escribir "Ingresa numero para factorial:"; Leer num;
        contador = 1; res = 1;
        Mientras contador <= num Hacer
            res = res * contador;
            contador = contador + 1;
        Fin Mientras
        Escribir "Factorial: ", res;
    FinFuncion
    
    Funcion calculoPotencia()
        Definir base, exponente, res Como Real;
        Escribir "Ingresa base:"; Leer base;
        Escribir "Ingresa exp:"; Leer exponente;
        res = base ^ exponente;
        Escribir "Potencia: ", res;
    FinFuncion
    
    Definir opcion Como Entero;
    Escribir "--- MENU AVANZADO ---";
    Escribir "1. Factorial";
    Escribir "2. Potencia";
    Leer opcion;
    Si opcion == 1 Entonces
        calculoFactorial();
    SiNo
        calculoPotencia();
    FinSi
FinAlgoritmo
