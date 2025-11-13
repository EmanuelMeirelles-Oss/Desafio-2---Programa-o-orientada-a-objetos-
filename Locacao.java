public class Locacao {
    private Imovel imovel;
    private Proprietario proprietario;
    private Corretor corretor;
    private Locatario locatario;

    public Locacao(Imovel imovel, Proprietario proprietario, Corretor corretor, Locatario locatario) {
        this.imovel = imovel;
        this.proprietario = proprietario;
        this.corretor = corretor;
        this.locatario = locatario;
    }

    public void enviarCobranca() {
        System.out.println("Cobrando " + locatario.getNome() + " pelo imóvel em " + imovel.getEndereco());
    }

    public void pagarProprietario() {
        System.out.println("Pagando R$ " + imovel.getValorAluguel() + " a " + proprietario.getNome());
        double comissao = imovel.getValorAluguel() * 0.05;
        corretor.adicionarComissao(comissao);
        System.out.println("Comissão de R$ " + comissao + " adicionada ao corretor " + corretor.getNome());
    }
}
