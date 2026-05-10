//Exercicio 04

import java.time.LocalDate;

public class CalculadoraDePrazo {
        public static void main(String[] args) {

            LocalDate data1 = LocalDate.of(2026, 5, 26);
            System.out.println("Data final " + data1.plusDays(90));
            System.out.println("Data final " + data1.plusMonths(3));

            // em dia ela irá verificar os dias corridos e contara os dias 29, 30 e 31.

    }
}

