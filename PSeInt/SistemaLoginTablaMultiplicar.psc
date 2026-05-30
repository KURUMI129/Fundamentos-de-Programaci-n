Algoritmo SistemaLoginTablaMultiplicar
    Definir contraCorrecta, contrasenaIngresada Como Cadena;
    Definir multiplicando, contador Como Entero;
    contraCorrecta = "123456";
    
    Escribir "--- LOGIN SEGURO ---";
    Repetir
        Escribir "Escribe la contrasena:";
        Leer contrasenaIngresada;
    Hasta Que contrasenaIngresada == contraCorrecta;
    
    Escribir "Acceso Autorizado. Bienvenido!";
    Escribir "Que tabla deseas ver?:";
    Leer multiplicando;
    
    Para contador = 1 Hasta 10 Hacer
        Escribir multiplicando, " x ", contador, " = ", (multiplicando * contador);
    FinPara
FinAlgoritmo
