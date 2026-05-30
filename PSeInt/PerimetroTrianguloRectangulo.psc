Algoritmo PerimetroTrianguloRectangulo
    Definir base, altura, teorema, hipotenusa, perimetro Como Real;
    Escribir "--- TEOREMA DE PITAGORAS ---";
    Escribir "Ingresa la base:"; Leer base;
    Escribir "Ingresa la altura:"; Leer altura;
    
    teorema = (base*base) + (altura*altura);
    hipotenusa = RC(teorema);
    perimetro = base + altura + hipotenusa;
    
    Escribir "-> El perimetro del triangulo es: ", perimetro;
FinAlgoritmo
