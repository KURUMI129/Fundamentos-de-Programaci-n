Algoritmo ConversorSegundos
    Definir segTotal, horas, minutos, segFaltantes Como Entero;
    Escribir "--- CONVERSOR DE TIEMPO ---";
    Escribir "Ingresa los segundos totales:";
    Leer segTotal;
    
    horas = Trunc(segTotal / 3600);
    minutos = Trunc(segTotal / 60) MOD 60;
    segFaltantes = segTotal MOD 60;
    
    Escribir "-> ", horas, " Horas, ", minutos, " Min, ", segFaltantes, " Seg.";
FinAlgoritmo
