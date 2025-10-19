package Java8.stream;

import java.math.BigDecimal;
import java.util.List;

public class Funcionario {

    private String nome;
    private Integer idade;
    private BigDecimal salario;
    List<String> hobbies;

    public Funcionario(String nome, Integer idade, BigDecimal salario, List<String> hobbies) {
        this.nome = nome;
        this.idade = idade;
        this.salario = salario;
        this.hobbies = hobbies;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public BigDecimal getSalario() {
        return salario;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    public List<String> getHobbies() {
        return hobbies;
    }

    public void setHobbies(List<String> hobbies) {
        this.hobbies = hobbies;
    }
}
