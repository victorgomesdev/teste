import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Funcionario extends Pessoa {

    private String funcao;
    private BigDecimal salario;

    public Funcionario() {
        super();
    }

    public Funcionario(String nome, LocalDate dataNascimento, BigDecimal salario, String funcao) {
        super(nome, dataNascimento);
        this.salario = salario;
        this.funcao = funcao;
    }

    public String getFuncao() {
        return this.funcao;
    }

    public BigDecimal getSalario() {
        return this.salario;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public void setSalario(BigDecimal salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        String dataString = super.getDataNascimento().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        NumberFormat numberFormat = NumberFormat.getInstance(new Locale("pt", "BR"));
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        String salarioString = numberFormat.format(this.getSalario());

        return String.format("Funcionário [Nome: %s, Data de Nascimento: %s, Função: %s, Salário: R$%s]",
                super.getNome(), dataString, this.getFuncao(), salarioString);
    }
}