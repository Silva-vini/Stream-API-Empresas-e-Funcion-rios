import java.util.Comparator;
import java.util.List;

public class DepartamentoPessoal {

    public static List<Funcionario> filtrarSalario(List<Empresa> empresas) {
        return empresas.stream()
                .flatMap(t -> t.getFuncionarios().stream())
                .filter(a -> a.getDataNasc().getYear() >= 1975 && a.getDataNasc().getYear() <= 1985)
                .filter(a -> a.getSalario() <= 3000.00)
                .toList();
    }

    public static Integer somarPares (List<Integer> numeros){
        return numeros.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    public static List<String> maioresSalariosCltJovens (List<Empresa> empresas){
        return empresas.stream()
                .flatMap(t -> t.getFuncionarios().stream())
                .filter(a -> a.getIdade() < 25)
                .filter(a -> a.getContrato() == TipoContrato.CLT)
                .sorted(Comparator.comparingDouble(Funcionario::getSalario).reversed())
                .limit(30)
                .map(a -> a.getNome() + ": R$ " + a.getSalario())
                .toList();
    }
}
