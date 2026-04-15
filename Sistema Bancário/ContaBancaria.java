// Exceções personalizadas
class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String msg) {
        super(msg);
    }
}

class ContaInativaException extends Exception {
    public ContaInativaException(String msg) {
        super(msg);
    }
}

class ValorInvalidoException extends RuntimeException {
    public ValorInvalidoException(String msg) {
        super(msg);
    }
}

// Classe principal
class ContaBancaria {
    private String numero;
    private String titular;
    private double saldo;
    private boolean ativa;

    public ContaBancaria(String numero, String titular, double saldo, boolean ativa) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
        this.ativa = ativa;
    }

    public void sacar(double valor) throws SaldoInsuficienteException, ContaInativaException {
        if (valor <= 0) {
            throw new ValorInvalidoException("Valor inválido para saque!");
        }
        if (!ativa) {
            throw new ContaInativaException("Conta está inativa!");
        }
        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente!");
        }
        saldo -= valor;
        System.out.println("Saque realizado. Novo saldo: " + saldo);
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new ValorInvalidoException("Valor inválido para depósito!");
        }
        saldo += valor;
        System.out.println("Depósito realizado. Novo saldo: " + saldo);
    }
}
