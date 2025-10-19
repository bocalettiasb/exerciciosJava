package Java8.solid.SRP;

public class Single_Responsibility_Principle {

// Single Responsibility Principle (SRP) – Princípio da Responsabilidade Única

/*
    O Princípio da Responsabilidade Única afirma que uma classe deve ter uma, e somente uma, razão para mudar.
    Em outras palavras, uma classe deve ter apenas uma responsabilidade ou um propósito bem definido.
    Este princípio é fundamental para manter o código modular, fácil de entender e de manter.
 */

// Exemplo de violação do SRP:
//public class Relatorio {
//    public String gerarRelatorio() {
//        // Gera e retorna o conteúdo do relatório
//        return "Relatório";
//    }
//
//    public void salvarRelatorio(String conteudo) {
//        // Salva o relatório no sistema de arquivos
//    }
//
//    public void enviarRelatorioEmail(String email, String conteudo) {
//        // Envia o relatório por email
//    }
//}

// Aplicando o SRP:
    public static class GeradorRelatorio {
        public String gerar() {
            // Gera e retorna o conteúdo do relatório
            return "Relatório";
        }
    }

    public static class RelatorioRepository {
        public void salvar(String conteudo) {
            // Salva o relatório no sistema de arquivos
        }
    }

    public static class EmissorRelatorio {
        public void enviarEmail(String email, String conteudo) {
            // Envia o relatório por email
        }
    }

    public static void main(String[] args) {

        GeradorRelatorio geradorRelatorio = new GeradorRelatorio();
        geradorRelatorio.gerar();

        RelatorioRepository repository = new RelatorioRepository();
        repository.salvar("Teste");

        EmissorRelatorio emissorRelatorio = new EmissorRelatorio();
        emissorRelatorio.enviarEmail("", "");

    }

}
