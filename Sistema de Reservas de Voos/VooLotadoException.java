

public class VooLotadoException extends Exception {
    public VooLotadoException(String msg) { super(msg); }
}

class VooCanceladoException extends Exception {
    public VooCanceladoException(String msg) { super(msg); }
}

class ValorInvalidoException extends RuntimeException {
    public ValorInvalidoException(String msg) { super(msg); }
}

class Voo {
    private String numeroVoo;
    private int assentosDisponiveis;
    private double valorPassagem;
    private boolean cancelado = false;

    public Voo(String numeroVoo, int assentosDisponiveis, double valorPassagem) {
        this.numeroVoo = numeroVoo;
        this.assentosDisponiveis = assentosDisponiveis;
        this.valorPassagem = valorPassagem;
    }

    public void reservarAssento(int quantidade, double valorPago) throws VooLotadoException {
        if (quantidade <= 0) throw new ValorInvalidoException("Quantidade inválida!");
        if (quantidade > assentosDisponiveis) throw new VooLotadoException("Voo lotado!");
        if (valorPago < quantidade * valorPassagem) throw new ValorInvalidoException("Valor insuficiente!");

        assentosDisponiveis -= quantidade;
        System.out.println("Reserva realizada. Assentos restantes: " + assentosDisponiveis);
    }

    public void cancelarVoo() throws VooCanceladoException {
        cancelado = true;
        throw new VooCanceladoException("Voo cancelado!");
    }
}
 {
    
}
