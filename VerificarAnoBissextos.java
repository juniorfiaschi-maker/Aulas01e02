import java.time.LocalDate;



        public class VerificarAnoBissextos {
            public static void main(String[] args) {

                // Datas criadas usando Parse

                LocalDate ano01 = LocalDate.parse("1950-05-10");
                LocalDate ano02 = LocalDate.parse("2000-05-10");
                LocalDate ano03 = LocalDate.parse("1996-05-10");
                LocalDate ano04 = LocalDate.parse("2008-05-10");
                LocalDate ano05 = LocalDate.parse("1990-05-10");

                // verificando o se o ano é ou não é bissexto (true ou false)

                System.out.println("Os ano 01 é Bissextos? " + ano01.isLeapYear());
                System.out.println("Os ano 02 é Bissextos? " + ano02.isLeapYear());
                System.out.println("Os ano 03 é Bissextos? " + ano03.isLeapYear());
                System.out.println("Os ano 04 é Bissextos? " + ano04.isLeapYear());
                System.out.println("Os ano 05 é Bissextos? " + ano05.isLeapYear());


            }
        }
