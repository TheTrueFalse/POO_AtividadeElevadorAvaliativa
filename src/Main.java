import java.util.Scanner;
public class Main{
    public static void main (String[] args)
    {
        var scanner = new Scanner(System.in);
        boolean i = true;
        var Elevador = new Elevador();
        System.out.println("Bem vindo ao Elevador de 10 andares, escolha uma das opções:");
        while (i == true)
        {
            System.out.println("\n 1-Subir \n 2-Descer \n 3-Abrir Porta \n 4-Fechar Porta \n 5-Status da Porta " +
            "\n 6-Andar Atual \n 7-Sair do Elevador");
            int escolha = scanner.nextInt();

            switch (escolha)
            {
                case 1:
                    System.out.println("Subindo 1 andar!");
                    Elevador.subirAndar();
                    break;

                case 2:
                    System.out.println("Descendo 1 andar!");
                    Elevador.descerAndar();
                    break;

                case 3:
                    Elevador.abrePorta();
                    break;

                case 4:
                    Elevador.fechaPorta();
                    break;

                case 5:
                    if (Elevador.getPorta()) {System.out.println("A porta está aberta");}
                    else {System.out.println("A porta está fechada");}
                    break;

                case 6:
                    System.out.println("Você está no andar: " + Elevador.getAndar());
                    break;

                case 7:
                    System.out.println("Obrigado pelo passeio no Elevador!");
                    i = false;
                    break;

            }
        }
    }
}