package Java8.optional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class Curso {
    private String nome;
    private List<AlunoOptional> ListaAlunos;

    public Curso(String nome) {
        this.nome = nome;
        ListaAlunos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<AlunoOptional> getListaAlunos() {
        return ListaAlunos;
    }

    public void setListaAlunos(List<AlunoOptional> listaAlunos) {
        ListaAlunos = listaAlunos;
    }
}

class AlunoOptional {

    Optional<Matricula> matricula;
    String nome;

    public AlunoOptional(String nome) {
        this.nome = nome;
        this.matricula = Optional.empty();
    }

    public Optional<Matricula> getMatricula() {
        return matricula;
    }

    public void setMatricula(Matricula matricula) {
        this.matricula = Optional.of(matricula);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}

class Matricula{

    private String numero;

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Matricula(String numero) {
        this.numero = numero;
    }
}

public class OptionalExemplo {

    public static void main(String[] args) {

        Curso cursoAdm = new Curso("Administração");

        AlunoOptional jose = new AlunoOptional("José");
        jose.setMatricula(new Matricula("11100"));
        cursoAdm.getListaAlunos().add(jose);

        AlunoOptional maria = new AlunoOptional("Maria");
        maria.setMatricula(new Matricula("11101"));
        cursoAdm.getListaAlunos().add(maria);

        AlunoOptional ana = new AlunoOptional("Ana");
        cursoAdm.getListaAlunos().add(ana);

        AlunoOptional paulo = new AlunoOptional("Paulo");
        paulo.setMatricula(new Matricula("11103"));
        cursoAdm.getListaAlunos().add(paulo);

        cursoAdm.getListaAlunos().stream()
                .filter(aluno -> aluno.getMatricula().isPresent())
                .forEach(aluno -> System.out.println(aluno.nome + " - " + aluno.getMatricula().get().getNumero()));

    }

}

