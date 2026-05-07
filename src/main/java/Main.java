
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        float[][] matriz = new float[12][12];
        char t = sc.next().charAt(0);
        float soma = 0;

        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < 12; j++) {
                matriz[i][j] = sc.nextFloat();
            }
        }
        for (int j = 0; j < 12; j++) {
            soma += matriz[l][j];
        }
        if (t == 'S') {
            System.out.printf("%.1f%n", soma);
        } else if (t == 'M') {
            float media = soma / 12;
            System.out.printf("%.1f%n", media);
        }
    }
}
