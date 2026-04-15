public class VooTeste {
    public static void main(String[] args) {
        Voo voo = new Voo("AZ123", 2, 500);

        try {
            voo.reservarAssento(1, 500); // sucesso
            voo.reservarAssento(2, 1000); // voo lotado
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        try {
            voo.cancelarVoo(); // cancelamento
        } catch (VooCanceladoException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
