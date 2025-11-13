public class TesteSistema {
    public static void main(String[] args) {
        // Criando pessoas
        Proprietario proprietario = new Proprietario("Carlos Silva", "carlos@imobiliaria.com");
        Corretor corretor = new Corretor("Marina Souza", "marina@imobiliaria.com", 0);
        Locatario locatario1 = new Locatario("João Pereira", "joao@gmail.com");
        Locatario locatario2 = new Locatario("Ana Costa", "ana@gmail.com");

        // Criando imóveis
        Casa casa = new Casa("Rua das Flores, 123", 2500.00);
        Apartamento apartamento = new Apartamento("Av. Central, 999", 3000.00);

        // Criando locações
        Locacao locacaoCasa = new Locacao(casa, proprietario, corretor, locatario1);
        Locacao locacaoApto = new Locacao(apartamento, proprietario, corretor, locatario2);

        // Enviando cobranças
        System.out.println("===== Envio de Cobranças =====");
        locacaoCasa.enviarCobranca();
        locacaoApto.enviarCobranca();

        // Pagando proprietários e corretores
        System.out.println("\n===== Pagamentos =====");
        locacaoCasa.pagarProprietario();
        locacaoApto.pagarProprietario();

        // Mostrando comissão acumulada do corretor
        System.out.println("\n===== Comissão do Corretor =====");
        System.out.println("Total acumulado: R$ " + String.format("%.2f", corretor.getComissaoTotal()));
    }
}
