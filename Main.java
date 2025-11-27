public class Main {
    public static void main(String[] args) {

        Mercadinho mercado = new Mercadinho();

        mercado.adicionarCliente(new ClienteRegular("Lucas", 1500.0));
        mercado.adicionarCliente(new ClienteVip("Bia", 250.0, "95123"));
        mercado.adicionarCliente(new ClienteOuroVip("Cris", 500.0, "75321", "Rua A, 123"));

        mercado.imprimirClientes();

        System.out.println("\nValor total das compras: " + mercado.calcularTotal());
    }
}