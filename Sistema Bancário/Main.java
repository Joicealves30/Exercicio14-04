public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("123", "João", 1000, true);

        try {
            conta.sacar(2000); // saldo insuficiente
        } catch (SaldoInsuficienteException | ContaInativaException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            conta.sacar(-50); // valor inválido
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        conta.depositar(500); // depósito válido
    }
}
