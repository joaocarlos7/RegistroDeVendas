import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class  Menu {
    Repository repository = new Repository();
    Scanner sc = new Scanner(System.in);


    public void execute() {
        repository.loadFromJson();
        int option;

        do {
            showMenu();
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
                    repository.saveToJson();
                    System.out.println("Saindo..");
                    break;
                default:
                    System.out.println("Opção incorreta!");
            }
        } while (option != 5);

        sc.close();
    }

    public void showMenu(){
        System.out.println("======================");
        System.out.println("1. Cadastrar Venda");
        System.out.println("2. Cadastrar Devolução");
        System.out.println("3. Consultar Vendas");
        System.out.println("4. Excluir lançamento");
        System.out.println("5. Sair e Salvar");
    }

    public void registerSale(){
        TypeEntry type = TypeEntry.SELL;


        System.out.println("Digite o número do pedido: ");
        int numberID = sc.nextInt();
        if(numberID < 1 || repository.orderExists(numberID)){
            System.out.println("Pedido inválido");
            return;
        }
        System.out.println("Digite o valor da venda: ");
        double amount = sc.nextDouble();

        repository.addEntry(amount, type, numberID);
        System.out.println("Venda cadastrada com sucesso!");


    }

    public void consultSales(){

        System.out.println("Data inicial (AAAA-MM-DD)");
        LocalDate startDate = LocalDate.parse(sc.nextLine());

        System.out.println("Data final (AAAA-MM-DD)");
        LocalDate endDate = LocalDate.parse(sc.nextLine());

        ArrayList<Entry> result = repository.findByDateRange(startDate, endDate);

        if (result.isEmpty()){
            System.out.println("Nenhum registro encontrado!");
            return;
        }

        double total = 0;

        for (Entry entry : result){
            total += entry.getSaleValue();
        }
        System.out.println("Total de vendas no período: " + total);
    }

    public void deleteEntry(){
        System.out.println("Digite o número do pedido: ");
        int orderNumber =   sc.nextInt();
        sc.nextLine();

        boolean deleted = repository.deleteByOrderNumber(orderNumber);

        if (deleted){
            System.out.println("Pedido: " + orderNumber + " apagado");
        } else {
            System.out.println("Pedido não encontado.");
        }
    }

    public void registerReturn(){

        TypeEntry type = TypeEntry.RETURN;

        System.out.println("Digite o número do pedido para devolução: ");
        int orderNumber = sc.nextInt();
        sc.nextLine();

        Entry original = repository.findByOrderNumber(orderNumber);

        if (original == null) {
            System.out.println("Pedido não encontrado!");
            return;
        }

        if (original.getType() == TypeEntry.RETURN) {
            System.out.println("Esse pedido já é uma devolução!");
            return;
        }

        repository.addEntry(original.getSaleValue(), type, orderNumber);
        System.out.println("Devolução do pedido " + orderNumber + " registrada com sucesso!");
        repository.addEntry(original.getSaleValue(), type, orderNumber);
        System.out.println("Devolução do pedido " + orderNumber + " registrada com sucesso!");
        System.out.println("Valor devolvido: " + original.getSaleValue());
    }

}