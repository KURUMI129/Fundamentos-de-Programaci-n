Algoritmo EcuacionGeneral
    // Calculadora de formula general
    Funcion ecuacion(a, b, c)
        Definir result, x1, x2 Como Real;
        result = b*b-4*a*c;
        Si result < 0 Entonces
            Escribir "No se puede realizar (raices imaginarias)";
        SiNo
            x1 = (-b+(RC(result)))/(2*a);
            x2 = (-b-(RC(result)))/(2*a);
            Escribir "X1: ", x1;
            Escribir "X2: ", x2;
        FinSi
    FinFuncion
    
    Definir numA, numB, numC Como Entero;
    Escribir "--- RESOLUCION ECUACION CUADRATICA ---";
    Escribir "Ingresa el valor de A: "; Leer numA;
    Escribir "Ingresa el valor de B: "; Leer numB;
    Escribir "Ingresa el valor de C: "; Leer numC;
    ecuacion(numA, numB, numC);
FinAlgoritmo
