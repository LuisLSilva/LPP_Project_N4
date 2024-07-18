
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Electrodomestico> lista = new ArrayList<>();

        do {

            System.out.println();
            System.out.println("Escolhe uma seguinte opção:");
            System.out.println("1 - Registo de Electrodomésticos.");
            System.out.println("2 - Registo de Televisões.");
            System.out.println("3 - Registo de MicroOndas.");
            System.out.println("4 - Ver listas de Electrodomésticos.");
            System.out.println("5 - Sair do Programa.");
            System.out.println();

            System.out.print("Escolha:");
            Scanner input = new Scanner(System.in);
            int choice = input.nextInt();


            switch (choice) {

                case 1:
                    System.out.println("-- Registe um electrodoméstico -- ");
                    System.out.print("Marca:");
                    Scanner inputMarca = new Scanner(System.in);
                    String marca = inputMarca.next();

                    System.out.print("Potência Máxima:");
                    Scanner inputPotencia = new Scanner(System.in);
                    int potencia = inputPotencia.nextInt();

                    System.out.print("Estado:");
                    Scanner inputEstado = new Scanner(System.in);

                    Main application = new Main();
                    lista.add(new Electrodomestico(marca, potencia, application.convEstados(inputEstado.next())));

                    break;

                case 2:

                    System.out.println("-- Registe uma Televisão -- ");
                    System.out.print("Marca:");
                    Scanner inputMarca2 = new Scanner(System.in);
                    String marca2 = inputMarca2.next();

                    System.out.print("Potência Máxima:");
                    Scanner inputPotencia2 = new Scanner(System.in);
                    int potencia2 = inputPotencia2.nextInt();

                    System.out.print("Estado:");
                    Scanner inputEstado2 = new Scanner(System.in);
                    Main application2 = new Main();
                    boolean estado2 = application2.convEstados(inputEstado2.next());


                    System.out.print("Em que canal está?");
                    Scanner inputCanal = new Scanner(System.in);
                    int canal = inputCanal.nextInt();

                    System.out.print("Nível de Volume de som?");
                    Scanner inputSom = new Scanner(System.in);
                    int som = inputSom.nextInt();

                    System.out.print("Tamanho de Ecrã fixo?");
                    Scanner inputEcra = new Scanner(System.in);
                    int ecra = inputEcra.nextInt();


                    System.out.println("Referência à coluna de som:");
                    System.out.print("Potência?");
                    Scanner inputPotencia3 = new Scanner(System.in);
                    int potencia3 = inputPotencia3.nextInt();

                    System.out.print("Estado:");
                    Scanner inputEstado3 = new Scanner(System.in);
                    boolean estado3 = application2.convEstados(inputEstado3.next());

                    lista.add(new Tv(marca2, potencia2, estado2, canal, som, ecra, new ColunaSom(potencia3, estado3)));

                    break;

                case 3:

                    System.out.println("-- Registe um MicroOndas -- ");
                    System.out.print("Marca:");
                    Scanner inputMarca3 = new Scanner(System.in);
                    String marca3 = inputMarca3.next();

                    System.out.print("Potência Máxima:");
                    Scanner inputPotencia4 = new Scanner(System.in);
                    int potencia4 = inputPotencia4.nextInt();

                    System.out.print("Estado:");
                    Scanner inputEstado4 = new Scanner(System.in);
                    Main application3 = new Main();
                    boolean estado4 = application3.convEstados(inputEstado4.next());

                    System.out.print("Potência :");
                    Scanner inputPotencia5 = new Scanner(System.in);
                    int potencia5 = inputPotencia5.nextInt();

                    System.out.print("Tempo de Funcionamento:");
                    Scanner inputtempo = new Scanner(System.in);
                    int tempo = inputtempo.nextInt();


                    lista.add(new MicroOndas(marca3, potencia4, estado4, potencia5, tempo));

                    break;

                case 4:

                    System.out.println(lista);
                    break;

                case 5:
                    System.out.println("Saiu do programa.");
                    System.exit(0);
            }

        } while (true);
    }

    public boolean convEstados (String input){
        input = input.toLowerCase().trim();

        if (input.equals("ligado")) {
            return true;
        } else {
            return false;
        }
    }
}

