// Exercicio 02

import java.time.LocalDate;

public class ValidacaoEntrada {
    public static void main(String[] args) {

        //LocalDate d1 = LocalDate.of(2024, 13, 1);
        //LocalDate d2 = LocalDate.of(2024, 2, 30);

        //System.out.println(d1);

        // Dessa forma o java apresenta seguinte erro:"Exception in thread "main" java.time.DateTimeException: Invalid value for MonthOfYear (valid values 1 - 12):
        // 13", ou seja, ele identifica que não existe o mes 13.

        // Da mesma forma ele identifica que não existe o dia 30 em fev de 2024(é ano bissexto e possui 29 dias)

        // Forma correta abaixo:

        LocalDate d1 = LocalDate.of(2024, 12, 1);
        LocalDate d2 = LocalDate.of(2024, 2, 29);

        System.out.println(d1);
        System.out.println(d2);
    }
}
