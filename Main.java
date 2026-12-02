import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[10];
        double[] precos = new double[10];
        int quantidade = 0;


            System.out.println("==== CARINHO DE COMPRAS ===== ");
            System.out.println("Escolha uma opcao :");
            System.out.println("1- Adicionar compra: ");
            System.out.println("2- Ver total :");
            System.out.println("3- Listar todas os Itens: ");
            System.out.println("4- Sair :");
            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.println(" Digitre o nome do produto :");
                String produto = sc.nextLine();
                System.out.println("Digite o Preço :");
                double preco = sc.nextDouble();
                sc.nextLine();

                nomes[quantidade] = produto;
                precos[quantidade] = preco;
                quantidade ++;

                System.out.println("Produto adicionado");


            } else if (opcao == 2) {
                double total = 0;
                for(int i = 0; i < quantidade; i ++){
                    total +=precos[i];
                }
                System.out.printf("\n total: R$ %.2f%n%n",  total);

            }else if (opcao ==3){
                if( quantidade ==0){
                    System.out.println("Carrinho vazio: ");
                } else{
                    System.out.println("\n Itnes no carrinho: ");
                    for(int i =0; i < quantidade ; i ++){
                        System.out.printf(" %d. %s - R$ %.@f%n", (i+1), nomes[i], precos[i]);

                    }
                    double total = 0 ;
                    for (int i = 0 ; i < quantidade ; i ++){
                        total += precos [i];
                    }
                    System.out.printf("---------------- %n total : R$ %.2f%n%n", total);
                }
            }else if (opcao == 4){
                System.out.println("\n ate logo:");

            }else{
                System.out.println("opcao Invalida;");
            }

            
    }
}
