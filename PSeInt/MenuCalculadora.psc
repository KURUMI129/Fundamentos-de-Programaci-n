Algoritmo MenuCalculadora
    Funcion res <- sumar(n1, n2)
        Definir res Como Real; res = n1 + n2;
    FinFuncion
    Funcion res <- restar(n1, n2)
        Definir res Como Real; res = n1 - n2;
    FinFuncion
    
    Definir numA, numB Como Real;
    Escribir "--- MINICALCULADORA ---";
    Escribir "Num 1:"; Leer numA;
    Escribir "Num 2:"; Leer numB;
    Escribir "Suma: ", sumar(numA, numB);
    Escribir "Resta: ", restar(numA, numB);
FinAlgoritmo
