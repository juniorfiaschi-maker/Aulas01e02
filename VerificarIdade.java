// Exercicio 05

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class VerificarIdade {
    public static void main(String[] args) {

        LocalDate minhaIdade = LocalDate.of(1985, 11, 13);
        System.out.println("minhaIdade - " + minhaIdade);

        LocalDate hoje = LocalDate.now();

        long idade = ChronoUnit.YEARS.between(minhaIdade, hoje);

        System.out.println("idade: " + idade);

        if (idade >= 18) {
            System.out.println("Maior de idade");
        } else if (idade <= 18) {
            System.out.println("Menor de idade");

        }
    }
}
