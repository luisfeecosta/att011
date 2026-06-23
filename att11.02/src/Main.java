import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Item {
    String nome;
    double preco;

    Item(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }
}

public class Main {
    public static void main(String[] args) {
        Item[] itensDisponiveis = {
            new Item("Quadrinho", 15.00),
            new Item("Chaveiro", 5.00),
            new Item("Busto", 10.00),
            new Item("Adesivo", 1.00),
            new Item("Poster", 25.00),
            new Item("Camiseta", 25.00),
            new Item("Caneta", 3.00),
            new Item("Miniatura", 20.00)
        };

        String nivelCliente = "Ouro"; 
        int quantidadeItens = 0;

        if (nivelCliente.equalsIgnoreCase("Bronze")) {
            quantidadeItens = 3;
        } else if (nivelCliente.equalsIgnoreCase("Prata")) {
            quantidadeItens = 5;
        } else if (nivelCliente.equalsIgnoreCase("Ouro")) {
            quantidadeItens = 7;
        } else if (nivelCliente.equalsIgnoreCase("Platina")) {
            quantidadeItens = 10;
        }

        List<Item> caixa = new ArrayList<>();
        Random random = new Random();
        double valorTotal = 0;

        for (int i = 0; i < quantidadeItens; i++) {
            int indiceAleatorio = random.nextInt(itensDisponiveis.length);
            Item itemSorteado = itensDisponiveis[indiceAleatorio];
            caixa.add(itemSorteado);
            valorTotal += itemSorteado.preco;
        }

        System.out.println("=== CAIXA DE ASSINATURA ===");
        System.out.println("Nivel do Cliente: " + nivelCliente);
        System.out.println("Quantidade de itens: " + quantidadeItens);
        System.out.println("---------------------------");
        System.out.println("Itens inclusos:");
        
        for (Item item : caixa) {
            System.out.println("- " + item.nome + " (R$ " + item.preco + ")");
        }
        
        System.out.println("---------------------------");
        System.out.println("Valor Total da Caixa: R$ " + valorTotal);
    }
}