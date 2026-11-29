package br.ufes;
import br.ufes.cliente.ClienteService;
import br.ufes.item.ItemService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ClienteService clienteService;
    private final ItemService itemService;

    public DataSeeder(ClienteService clienteService, ItemService itemService) {
        this.clienteService = clienteService;
        this.itemService = itemService;
    }

    @Override
    public void run(String... args) {
        if (clienteService.listar().isEmpty()) {
            popularClientes();
        }
        if (itemService.listar().isEmpty()) {
            popularItens();
        }
    }

    private void popularClientes() {
        clienteService.cadastrar("Ana Paula Silva", "Rua das Flores, 120 - Centro");
        clienteService.cadastrar("Bruno Oliveira", "Av. Jerônimo Monteiro, 450 - Vila Rica");
        clienteService.cadastrar("Carla Mendes", "Rua Dr. Wanderley, 88 - Guararema");
        clienteService.cadastrar("Diego Santos", "Rua XV de Novembro, 310 - Centro");
        clienteService.cadastrar("Eduarda Costa", "Travessa São José, 45 - Cobranca");
        clienteService.cadastrar("Felipe Almeida", "Rua Coronel Chaboudt, 200 - Centro");
        clienteService.cadastrar("Gabriela Rocha", "Av. Beira Rio, 715 - Prainha");
        clienteService.cadastrar("Henrique Lima", "Rua sete de Setembro, 92 - Campo");
        clienteService.cadastrar("Isabela Martins", "Rua Projetada, 14 - Bela Vista");
        clienteService.cadastrar("João Pedro Souza", "Rua Santo Antônio, 530 - Vila do Sul");
    }

    private void popularItens() {
        itemService.cadastrar("Arroz Branco Tipo 1 (5kg)", 27.90, 40);
        itemService.cadastrar("Feijão Carioca (1kg)", 8.50, 50);
        itemService.cadastrar("Açúcar Refinado (1kg)", 4.80, 60);
        itemService.cadastrar("Café Torrado e Moído (500g)", 18.90, 35);
        itemService.cadastrar("Óleo de Soja (900ml)", 7.20, 45);
        itemService.cadastrar("Macarrão Espaguete (500g)", 4.50, 55);
        itemService.cadastrar("Leite Integral UHT (1L)", 5.40, 70);
        itemService.cadastrar("Bandeja de Ovos Brancos (12 un.)", 11.90, 30);
        itemService.cadastrar("Pão de Forma Tradicional (500g)", 8.90, 25);
        itemService.cadastrar("Peito de Frango Congelado (1kg)", 19.90, 20);
        itemService.cadastrar("Banana Prata (kg)", 6.50, 30);
        itemService.cadastrar("Tomate Italiano (kg)", 7.90, 25);
        itemService.cadastrar("Sabão em Pó (1,6kg)", 22.50, 30);
        itemService.cadastrar("Detergente Líquido Neutro (500ml)", 2.75, 80);
        itemService.cadastrar("Papel Higiênico Folha Dupla (12 rolos)", 18.50, 35);
    }
}