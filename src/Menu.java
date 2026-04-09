import java.time.LocalDate;
import java.util.Scanner;

public class Menu {
    Scanner sc = new Scanner(System.in);

    public void showMenu() {
        int option;

        do {
            execute();
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    registerSale();
                    break;
                case 2:
                    registerReturn();
                    break;
                case 3:
                    consultSales();
                    break;
                case 4:
                    deleteEntry();
                    break;
                case 5:
                    System.out.println("Saindo..");
                    break;
                default:
                    System.out.println("Opção incorreta!");
            }
        } while (option != 5);

        sc.close();
    }

    public void execute(){
        System.out.println("====================");
        System.out.println("1. Cadastrar Venda");
        System.out.println("2. Cadastrar Devolução");
        System.out.println("3. Consultar Vendas");
        System.out.println("4. Excluir lançamento");
        System.out.println("5. Sair e Salvar");
    }

    
    public void registerSale(){}
    public void registerReturn(){}
    public void consultSales(){}
    public void deleteEntry(){}

}