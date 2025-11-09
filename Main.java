import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Digite a expressão a ser verificada: ");
        String expressao = ler.nextLine();

        Padronizacao ver = new Padronizacao();

        if (ver.verificaExpressao(expressao)) {
            System.out.println("Expressão correta!");
        } 
        else {
            System.out.println("Expressão incorreta!\n");
        }
        while(true){
            System.out.println("Deseja verificar mais expressões? Se 'Sim', digite 1, se 'Não', digite 0!");
            int teste = ler.nextInt();
            switch (teste) {
                case 1:
                    if (ver.verificaExpressao(expressao)) {
                        System.out.println("Expressão correta!");
                    } 
                    else {
                        System.out.println("Expressão incorreta!");
                    }
                    break;
                case 0:
                    break;
            }
            break;
        }
    }
}

