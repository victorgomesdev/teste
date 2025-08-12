import java.math.BigDecimal;
import java.time.LocalDate;

public class FuncionarioBuilder {

    private Funcionario funcionario;

    public FuncionarioBuilder() {
        this.funcionario = new Funcionario();
    }

    public FuncionarioBuilder setNome(String nome) {
        funcionario.setNome(nome);
        return this;
    }

    public FuncionarioBuilder setFuncao(String funcao) {
        funcionario.setFuncao(funcao);
        return this;
    }

    public FuncionarioBuilder setSalario(BigDecimal salario) {
        funcionario.setSalario(salario);
        return this;
    }

    public FuncionarioBuilder setDataNascimento(LocalDate dataNascimento) {
        funcionario.setDataNascimento(dataNascimento);
        return this;
    }

    public Funcionario build() {
        return funcionario;
    }
}