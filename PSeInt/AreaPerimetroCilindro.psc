Algoritmo AreaPerimetroCilindro
    Definir area, perimetro, radio, altura, pio Como Real;
    pio = 3.14159;
    Escribir "--- CILINDRO CALCULOS ---";
    Escribir "Ingresa radio:"; Leer radio;
    Escribir "Ingresa altura:"; Leer altura;
    
    area = 2 * pio * radio * (radio + altura);
    perimetro = (2 * pio * radio) * altura; 
    
    Escribir "-> Area: ", area;
FinAlgoritmo
