import java.util.Scanner;

public class sistemadeentrada {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Qual sua idade?: ");
        int idade = scanner.nextInt();

        System.out.println("Você tem convite? (true/false): ");
        boolean convite = scanner.nextBoolean();

        System.out.println("Você é Vip? (true/false): ");
        boolean vip = scanner.nextBoolean();

        if (vip && idade <= 17) {
            System.out.println("Tem VIP, mas é menor de idade - entrada negada");
        }
        else if (vip) {
            System.out.println("Entrada liberada - VIP");
        }
        else if (convite && idade >= 18) {
            System.out.println("Entrada liberada com convite");
        }
        else if (convite && idade < 18) {
            System.out.println("Menor de idade, entrada negada");
        }
        else {
            System.out.println("Entrada negada, sem convite");
        }

        scanner.close();
    }
}
