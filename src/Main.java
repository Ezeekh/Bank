import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        double saldo = 0;
        boolean go = true;
        int val;

        while(go){
            System.out.println("°°°°°°°°°°°°°°°°°°");
            System.out.println("Iris Enskilda Bank");
            System.out.println("°°°°°°°°°°°°°°°°°°");
            System.out.println("1. Saldo");
            System.out.println("2. Insättning");
            System.out.println("3. Uttag");
            System.out.println("4. Avsluta");
            System.out.println("°°°°°°°°°°°°°°°°°°");

            System.out.print("Välj (1-4): ");
            val = scanner.nextInt();

            switch(val){
                case 1 -> visaSaldo(saldo);
                case 2 -> saldo += insattning();
                case 3 -> saldo -= mangd(saldo);
                case 4 -> go = false;
                default -> System.out.println("Siffror kan vara svåra, välj 1-4");
            }
        }

        System.out.println("°°°°°°°°°°°°°°°°°°°°°°°°°°°");
        System.out.println("Ha en fortsatt trevlig dag!");
        System.out.println("°°°°°°°°°°°°°°°°°°°°°°°°°°°");

        scanner.close();
    }

    static void visaSaldo(double saldo){
        System.out.println("°°°°°°°°°°°°°°°°°°");
        System.out.printf("%.2fkr\n", saldo);
    }
    static double insattning(){

        double mangd;

        System.out.print("Ange insättningsmängd ");
        mangd = scanner.nextDouble();

        if(mangd < 0){
            System.out.println("Kan inte göra insättning med negativt tal");
            return 0;
        }
        else{
            return mangd;
        }
    }
    static double mangd(double balance){

        double mangd;

        System.out.print("Ange Uttag: ");
        mangd = scanner.nextDouble();

        if(mangd > balance){
            System.out.println("Otillräcklig tillgång");
            return 0;
        }
        else if(mangd < 0){
            System.out.println("Mängd kan inte vara negativ");
            return 0;
        }
        else{
            return mangd;
        }
    }
}