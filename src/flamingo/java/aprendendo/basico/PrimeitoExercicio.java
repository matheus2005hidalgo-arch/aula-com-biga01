package flamingo.java.aprendendo.basico;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PrimeitoExercicio {
    public static void main(String[]args){


        LocalDate dataAtual = LocalDate.now();
        DateTimeFormatter formato =  DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String nome= "Mathh";
        String endereco = "Rua Otimga";
        float salario = 15000;
        System.out.printf("Eu %s, morando no endereco %s confirmo o salario de %f na data %s", nome,endereco,salario,dataAtual);

    }
}
