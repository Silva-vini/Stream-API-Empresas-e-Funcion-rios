import java.time.LocalDate;
import java.time.Period;

public class Funcionario {

    private String nome;
    private LocalDate dataNasc;
    private double salario;
    private TipoContrato contrato;

    public Funcionario(String nome, LocalDate dataNasc, double salario, TipoContrato contrato) {
        this.nome = nome;
        this.dataNasc = dataNasc;
        this.salario = salario;
        this.contrato = contrato;
    }

    public int getIdade() {
        LocalDate hoje = LocalDate.now();
        return Period.between(dataNasc, hoje).getYears();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(LocalDate dataNasc) {
        this.dataNasc = dataNasc;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public TipoContrato getContrato() {
        return contrato;
    }

    public void setContrato(TipoContrato contrato) {
        this.contrato = contrato;
    }

    @Override
    public String toString() {
        return "Funcionario\n" +
                "Nome: " + nome + "\n" +
                "Data de Nascimento: " + dataNasc + "\n" +
                "Idade: " + getIdade() +  "\n" +
                "Salario: " + salario + "\n" +
                "Contrato: " + contrato;
    }
}
