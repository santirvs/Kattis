package Others.Easy.Puntuacion_1_1_a_1_9._1_6;

import java.io.IOException;
import java.util.Scanner;


public class PassportDates {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        String dia = sc.next();
        sc.next();  //Ignorar el mes en icelandic
        String mes = sc.next();
        String anyo = sc.next();

        String mesFormateado = "";
        switch (mes) {
            case "/JAN":
                mesFormateado = "-01-";
                break;
            case "/FEB":
                mesFormateado = "-02-";
                break;
            case "/MAR":
                mesFormateado = "-03-";
                break;
            case "/APR":
                mesFormateado = "-04-";
                break;
            case "/MAY":
                mesFormateado = "-05-";
                break;
            case "/JUN":
                mesFormateado = "-06-";
                break;
            case "/JUL":
                mesFormateado = "-07-";
                break;
            case "/AUG":
                mesFormateado = "-08-";
                break;
            case "/SEP":
                mesFormateado = "-09-";
                break;
            case "/OCT":
                mesFormateado = "-10-";
                break;
            case "/NOV":
                mesFormateado = "-11-";
                break;
            case "/DEC":
                mesFormateado = "-12-";
                break;
        }

        System.out.println("20"+ anyo + mesFormateado + dia);


    }
}


