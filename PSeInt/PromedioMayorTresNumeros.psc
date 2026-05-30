Algoritmo PromedioMayorTresNumeros
    Definir n1, n2, n3 Como Entero;
    Definir promedio Como Real;
    Escribir "--- PROMEDIO Y MAYOR DE TRES ---";
    Escribir "Ingresa tres numeros diferentes:";
    Leer n1, n2, n3;
    
    promedio = (n1 + n2 + n3) / 3.0;
    Escribir "-> Promedio: ", promedio;
    
    Si n1 > n2 Y n1 > n3 Entonces
        Escribir "-> Mayor: ", n1;
    SiNo
        Si n2 > n1 Y n2 > n3 Entonces
            Escribir "-> Mayor: ", n2;
        SiNo
            Escribir "-> Mayor: ", n3;
        FinSi
    FinSi
FinAlgoritmo
