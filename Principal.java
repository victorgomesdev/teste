import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {

    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<Funcionario>();

        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios
                .add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios
                .add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        funcionarios.removeIf(f -> f.getNome() == "João");

        System.out.println("-------------------- Funcionários sem 'João' -------------------------");
        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario);
        }
        System.out.println("\n");

        funcionarios = funcionarios
                .stream()
                .map(f -> {
                    f.setSalario(f.getSalario().multiply(new BigDecimal("1.1")));
                    return f;
                }).collect(Collectors.toList());

        System.out.println("-------------------- Funcionários depois do aumento -------------------------");
        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario);
        }
        System.out.println("\n");

        Map<String, List<Funcionario>> funcionariosAgrupados = funcionarios
                .stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        System.out.println("-------------------- Funcionários agrupados -------------------------");
        funcionariosAgrupados.forEach((funcao, lista) -> {
            System.out.println(String.format("Função: %s", funcao));
            lista.forEach(funcionario -> {
                System.out.println(funcionario);
            });

            System.out.println("\n");
        });

        System.out.println("----------------- Funcionários que fazem aniversário nos meses 10 e 12 ----------------");
        funcionarios.stream()
                .filter(f -> f.getDataNascimento().getMonthValue() == 10 || f.getDataNascimento().getMonthValue() == 12)
                .forEach(f -> System.out.println(f));
        System.out.println("\n");

        System.out.println("-------------------- Funcionário mais velho ---------------------");

        Funcionario maisVelho = funcionarios
                .stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento)).get();

        System.out.println(String.format("Nome: %s, Idade: %d", maisVelho.getNome(),
                Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears()));
        System.out.println("\n");

        System.out.println("------------------- Ordem alfabética -----------------");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(System.out::println);
        System.out.println("\n");

        System.out.println("--------------- Soma dos salários dos funcionários -----------------");

        NumberFormat numberFormat = NumberFormat.getInstance(new Locale("pt", "BR"));
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        BigDecimal soma = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println(String.format("R$%s", numberFormat.format(soma)));
        System.out.println("\n");

        System.out.println("------------- Quantidade de salários mínimos ganhos ------------");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        List<Map<String, BigDecimal>> multiplos = funcionarios.stream()
                .map(f -> {
                    Map<String, BigDecimal> mapa = new HashMap<>();
                    mapa.put(f.getNome(), f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP));
                    return mapa;
                })
                .collect(Collectors.toList());
        multiplos.forEach(f -> {
            f.forEach((nome, quantidade) -> System.out.println(nome + " ganha " + quantidade + " salários."));
        });
    }
}