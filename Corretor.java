public class Corretor {
    private String nome;
    private String email;
    private double comissaoTotal;

    public Corretor(String nome, String email, double comissaoTotal) {
        this.nome = nome;
        this.email = email;
        this.comissaoTotal = comissaoTotal;
    }

    public String getNome() {
        return nome;
    }

    public void adicionarComissao(double valor) {
        comissaoTotal += valor;
    }

    public double getComissaoTotal() {
        return comissaoTotal;
    }
}

