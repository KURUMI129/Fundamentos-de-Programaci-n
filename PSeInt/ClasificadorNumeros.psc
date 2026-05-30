Algoritmo ClasificadorNumeros
    Definir num Como Real;
    Escribir "--- CLASIFICADOR NUMERICO ---";
    Escribir "Escribe cualquier numero:";
    Leer num;
    
    Si num > 0 Entonces
        Escribir "-> El numero es positivo";
    SiNo
        Si num == 0 Entonces
            Escribir "-> El numero es cero";
        SiNo
            Escribir "-> El numero es negativo";
        FinSi
    FinSi
FinAlgoritmo
