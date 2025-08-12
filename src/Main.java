import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner en = new Scanner(System.in);

        System.out.print("Digite o primeiro numero: ");
        int num1 = en.nextInt();

        System.out.print("Digite o segundo numero: ");
        int num2 = en.nextInt();

        if (num1 > num2) {
            for (int i = num2; i <= num1; i++) {
                System.out.println(i);
            }
        } else {
            System.out.println("O primeiro numero deve ser maior que o segundo");
        }
    }
}
