//Exercicio 06

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class AgendaEventos {
    public static void main(String[] args) {

        // Eventos criados usando Parse

        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime evento01 = LocalDateTime.parse("2022-05-10T19:00:00");
        LocalDateTime evento02 = LocalDateTime.parse("2025-05-10T17:00:00");
        LocalDateTime evento03 = LocalDateTime.parse("2029-05-10T04:00:00");
        LocalDateTime evento04 = LocalDateTime.parse("2026-05-10T09:00:00");
        LocalDateTime evento05 = LocalDateTime.parse("2028-05-10T11:00:00");


        // Guardando os eventos que criei
        List<LocalDateTime> eventos = new ArrayList<>();
        eventos.add(evento01);
        eventos.add(evento02);
        eventos.add(evento03);
        eventos.add(evento04);
        eventos.add(evento05);


        // Organiza a lista na ordem
        Collections.sort(eventos);


        //Imprime a lista em ordem cronológica usando o laço for (busca o evento e lista na tela)
        System.out.println();
        System.out.println("Lista de eventos em ordem");
        for (LocalDateTime evento : eventos) {
            System.out.println(evento);
        }

        System.out.println();
        System.out.println("Lista de eventos futuros em ordem");
        for (LocalDateTime evento : eventos) {
            if (evento.isAfter(agora)) {
                System.out.println(evento);
            }
        }

        System.out.println();
        System.out.println("Lista de eventos passados em ordem");
        for (LocalDateTime evento : eventos) {
            if (evento.isBefore(agora)) {
                System.out.println(evento);

            }
        }

    }
}
