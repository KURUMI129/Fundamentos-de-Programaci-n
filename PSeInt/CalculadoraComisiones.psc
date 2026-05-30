Algoritmo CalculadoraComisiones
    Definir salarioBase Como Real;
    Definir dineroSemanal, comision Como Real;
    salarioBase = 1000;
    Escribir "--- CALCULO DE COMISION POR VENTAS ---";
    Escribir "Cuanto vendiste esta semana?:";
    Leer dineroSemanal;
    
    Si dineroSemanal >= 20000 Entonces
        comision = (dineroSemanal * 0.20) + salarioBase;
        Escribir "Bonificacion nivel Oro (20%)";
    SiNo
        Si dineroSemanal >= 10000 Entonces
            comision = (dineroSemanal * 0.10) + salarioBase;
            Escribir "Bonificacion nivel Plata (10%)";
        SiNo
            comision = salarioBase;
            Escribir "No hubo meta de bonificacion.";
        FinSi
    FinSi
    Escribir "-> Pago total: $", comision;
FinAlgoritmo
