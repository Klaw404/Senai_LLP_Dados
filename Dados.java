import java.util.Scanner;
import java.util.Random;

public class Dados {
    public static void main(String[] args){
        Scanner symt = new Scanner(System.in);
        Random symt8 = new Random();

        int[] dado = {1, 2, 3, 4, 5, 6};

        System.out.println("digite [1] para rodar o dado ou [2] para sair: ");
        int escolha = symt.nextInt();

        if(escolha == 1){
            int randomi = symt8.nextInt(dado.length);

            int numero = dado[randomi];

            if(numero == 1){
                System.out.println("+---------+");
                System.out.println("|         |");
                System.out.println("|    *    |");
                System.out.println("|         |");
                System.out.println("+---------+");
            }else if(numero == 2){
                System.out.println("+---------+");
                System.out.println("| *       |");
                System.out.println("|         |");
                System.out.println("|       * |");
                System.out.println("+---------+");
            }else if(numero == 3){
                System.out.println("+---------+");
                System.out.println("| *       |");
                System.out.println("|    *    |");
                System.out.println("|       * |");
                System.out.println("+---------+");
            }else if(numero == 4){
                System.out.println("+---------+");
                System.out.println("| *     * |");
                System.out.println("|         |");
                System.out.println("| *     * |");
                System.out.println("+---------+");
            }else if(numero == 5){
                System.out.println("+---------+");
                System.out.println("| *     * |");
                System.out.println("|    *    |");
                System.out.println("| *     * |");
                System.out.println("+---------+");
            }else if(numero == 6){
                System.out.println("+---------+");
                System.out.println("| *     * |");
                System.out.println("| *     * |");
                System.out.println("| *     * |");
                System.out.println("+---------+");
            }

        }else{
            System.exit(0);
        }

    }
}
