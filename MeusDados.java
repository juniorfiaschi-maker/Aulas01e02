//Exercicio 01

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class MeusDados {
    public static void main(String[] args) {

        LocalDate dataNascimento = LocalDate.of(1985,11,13);

        LocalTime acordar =  LocalTime.of(06,00,00);

        LocalDateTime ultimaAulaAda = LocalDateTime.parse("2026-05-07T19:15:00");

        System.out.println(dataNascimento);

        System.out.println(acordar);

        System.out.println(ultimaAulaAda);

    }
}
