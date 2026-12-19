import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Empresa empresa1 = new Empresa("Abai");
        Empresa empresa2 = new Empresa("Parla");

        // Nascidos antes de 1975 (1 a 10)
        Funcionario funcionario1 = new Funcionario("Alice", LocalDate.of(1970, 3, 12), 2200.00, TipoContrato.CLT);
        Funcionario funcionario2 = new Funcionario("Bernardo", LocalDate.of(1971, 7, 25), 3500.00, TipoContrato.PJ);
        Funcionario funcionario3 = new Funcionario("Camila", LocalDate.of(1972, 11, 2), 4100.00, TipoContrato.CLT);
        Funcionario funcionario4 = new Funcionario("Davi", LocalDate.of(1973, 1, 30), 2800.00, TipoContrato.CLT);
        Funcionario funcionario5 = new Funcionario("Eduarda", LocalDate.of(1974, 12, 31), 2500.00, TipoContrato.PJ);
        Funcionario funcionario6 = new Funcionario("Felipe", LocalDate.of(1974, 6, 10), 1900.00, TipoContrato.CLT);
        Funcionario funcionario7 = new Funcionario("Giovana", LocalDate.of(1972, 9, 14), 5200.00, TipoContrato.PJ);
        Funcionario funcionario8 = new Funcionario("Hugo", LocalDate.of(1971, 2, 20), 2600.00, TipoContrato.CLT);
        Funcionario funcionario9 = new Funcionario("Iara", LocalDate.of(1973, 8, 8), 3000.00, TipoContrato.CLT);
        Funcionario funcionario10 = new Funcionario("Jorge", LocalDate.of(1970, 12, 1), 2000.00, TipoContrato.PJ);

// Nascidos entre 1975 e 1985 (11 a 40)
        Funcionario funcionario11 = new Funcionario("Karina", LocalDate.of(1975, 1, 1), 3000.00, TipoContrato.CLT);
        Funcionario funcionario12 = new Funcionario("Leonardo", LocalDate.of(1975, 6, 15), 2999.99, TipoContrato.PJ);
        Funcionario funcionario13 = new Funcionario("Marina", LocalDate.of(1976, 4, 8), 3000.01, TipoContrato.CLT);
        Funcionario funcionario14 = new Funcionario("Nelson", LocalDate.of(1976, 9, 18), 2100.00, TipoContrato.CLT);
        Funcionario funcionario15 = new Funcionario("Olivia", LocalDate.of(1977, 2, 27), 2700.00, TipoContrato.PJ);
        Funcionario funcionario16 = new Funcionario("Paulo", LocalDate.of(1977, 10, 5), 3900.00, TipoContrato.CLT);
        Funcionario funcionario17 = new Funcionario("Queila", LocalDate.of(1978, 3, 10), 2800.00, TipoContrato.CLT);
        Funcionario funcionario18 = new Funcionario("Renato", LocalDate.of(1978, 12, 22), 1800.00, TipoContrato.PJ);
        Funcionario funcionario19 = new Funcionario("Sabrina", LocalDate.of(1979, 5, 17), 3200.00, TipoContrato.CLT);
        Funcionario funcionario20 = new Funcionario("Thiago", LocalDate.of(1979, 8, 14), 2450.00, TipoContrato.CLT);
        Funcionario funcionario21 = new Funcionario("Ursula", LocalDate.of(1980, 1, 9), 2950.00, TipoContrato.PJ);
        Funcionario funcionario22 = new Funcionario("Vinicius", LocalDate.of(1980, 6, 30), 4500.00, TipoContrato.CLT);
        Funcionario funcionario23 = new Funcionario("Wesley", LocalDate.of(1981, 3, 3), 2300.00, TipoContrato.CLT);
        Funcionario funcionario24 = new Funcionario("Yasmin", LocalDate.of(1981, 11, 5), 2600.00, TipoContrato.PJ);
        Funcionario funcionario25 = new Funcionario("Zeca", LocalDate.of(1982, 7, 22), 1500.00, TipoContrato.PJ);
        Funcionario funcionario26 = new Funcionario("Adriana", LocalDate.of(1982, 12, 12), 3100.00, TipoContrato.CLT);
        Funcionario funcionario27 = new Funcionario("Breno", LocalDate.of(1983, 4, 19), 2400.00, TipoContrato.CLT);
        Funcionario funcionario28 = new Funcionario("Cecília", LocalDate.of(1983, 9, 9), 5000.00, TipoContrato.PJ);
        Funcionario funcionario29 = new Funcionario("Danilo", LocalDate.of(1984, 2, 14), 2750.00, TipoContrato.CLT);
        Funcionario funcionario30 = new Funcionario("Elaine", LocalDate.of(1984, 7, 7), 2650.00, TipoContrato.PJ);
        Funcionario funcionario31 = new Funcionario("Fabio", LocalDate.of(1984, 10, 25), 3300.00, TipoContrato.CLT);
        Funcionario funcionario32 = new Funcionario("Gustavo", LocalDate.of(1985, 1, 1), 3000.00, TipoContrato.CLT);
        Funcionario funcionario33 = new Funcionario("Helena", LocalDate.of(1985, 12, 31), 2850.00, TipoContrato.CLT);
        Funcionario funcionario34 = new Funcionario("Igor", LocalDate.of(1985, 5, 20), 6000.00, TipoContrato.PJ);
        Funcionario funcionario35 = new Funcionario("Julia", LocalDate.of(1978, 6, 6), 2200.00, TipoContrato.CLT);
        Funcionario funcionario36 = new Funcionario("Kleber", LocalDate.of(1980, 10, 10), 2000.00, TipoContrato.CLT);
        Funcionario funcionario37 = new Funcionario("Luciana", LocalDate.of(1982, 2, 2), 2900.00, TipoContrato.CLT);
        Funcionario funcionario38 = new Funcionario("Mateus", LocalDate.of(1976, 12, 24), 3050.00, TipoContrato.CLT);
        Funcionario funcionario39 = new Funcionario("Natalia", LocalDate.of(1981, 8, 18), 3400.00, TipoContrato.PJ);
        Funcionario funcionario40 = new Funcionario("Otavio", LocalDate.of(1979, 11, 29), 2500.00, TipoContrato.PJ);

// Nascidos entre 1986 e 2001 (41 a 50)
        Funcionario funcionario41 = new Funcionario("Patricia", LocalDate.of(1986, 1, 1), 2000.00, TipoContrato.CLT);
        Funcionario funcionario42 = new Funcionario("Rodrigo", LocalDate.of(1988, 5, 18), 4500.00, TipoContrato.CLT);
        Funcionario funcionario43 = new Funcionario("Simone", LocalDate.of(1990, 2, 14), 5200.00, TipoContrato.PJ);
        Funcionario funcionario44 = new Funcionario("Tatiana", LocalDate.of(1992, 4, 20), 2300.00, TipoContrato.CLT);
        Funcionario funcionario45 = new Funcionario("Valter", LocalDate.of(1994, 1, 17), 6200.00, TipoContrato.CLT);
        Funcionario funcionario46 = new Funcionario("Wilma", LocalDate.of(1996, 3, 23), 2750.00, TipoContrato.PJ);
        Funcionario funcionario47 = new Funcionario("Xavier", LocalDate.of(1998, 7, 29), 3600.00, TipoContrato.CLT);
        Funcionario funcionario48 = new Funcionario("Yuri", LocalDate.of(2000, 12, 18), 3050.00, TipoContrato.CLT);
        Funcionario funcionario49 = new Funcionario("Zilda", LocalDate.of(2001, 12, 19), 7000.00, TipoContrato.CLT);
        Funcionario funcionario50 = new Funcionario("Alan", LocalDate.of(2001, 12, 20), 6500.00, TipoContrato.CLT);

// Nascidos entre 2002 e 2008, de 18 a 24 anos (51 a 90)
        Funcionario funcionario51 = new Funcionario("Bianca", LocalDate.of(2002, 3, 15), 2000.00, TipoContrato.CLT);
        Funcionario funcionario52 = new Funcionario("Caio", LocalDate.of(2003, 6, 20), 2100.00, TipoContrato.CLT);
        Funcionario funcionario53 = new Funcionario("Debora", LocalDate.of(2004, 9, 5), 2200.00, TipoContrato.CLT);
        Funcionario funcionario54 = new Funcionario("Enzo", LocalDate.of(2005, 1, 12), 9040.00, TipoContrato.PJ);
        Funcionario funcionario55 = new Funcionario("Fernanda", LocalDate.of(2006, 4, 18), 2300.00, TipoContrato.CLT);
        Funcionario funcionario56 = new Funcionario("Gael", LocalDate.of(2007, 7, 23), 2400.00, TipoContrato.CLT);
        Funcionario funcionario57 = new Funcionario("Heitor", LocalDate.of(2002, 10, 30), 2500.00, TipoContrato.CLT);
        Funcionario funcionario58 = new Funcionario("Isadora", LocalDate.of(2003, 2, 8), 2600.00, TipoContrato.CLT);
        Funcionario funcionario59 = new Funcionario("Joana", LocalDate.of(2004, 5, 14), 2700.00, TipoContrato.CLT);
        Funcionario funcionario60 = new Funcionario("Kaique", LocalDate.of(2005, 8, 27), 9080.00, TipoContrato.PJ);
        Funcionario funcionario61 = new Funcionario("Larissa", LocalDate.of(2006, 11, 3), 2800.00, TipoContrato.CLT);
        Funcionario funcionario62 = new Funcionario("Murilo", LocalDate.of(2007, 3, 16), 2900.00, TipoContrato.CLT);
        Funcionario funcionario63 = new Funcionario("Nicole", LocalDate.of(2002, 12, 25), 3000.00, TipoContrato.CLT);
        Funcionario funcionario64 = new Funcionario("Oscar", LocalDate.of(2003, 1, 9), 3100.00, TipoContrato.CLT);
        Funcionario funcionario65 = new Funcionario("Pedro", LocalDate.of(2004, 4, 21), 3200.00, TipoContrato.CLT);
        Funcionario funcionario66 = new Funcionario("Rafaela", LocalDate.of(2005, 7, 2), 9120.00, TipoContrato.PJ);
        Funcionario funcionario67 = new Funcionario("Samuel", LocalDate.of(2006, 10, 13), 3300.00, TipoContrato.CLT);
        Funcionario funcionario68 = new Funcionario("Talita", LocalDate.of(2007, 2, 28), 3400.00, TipoContrato.CLT);
        Funcionario funcionario69 = new Funcionario("Ulisses", LocalDate.of(2002, 5, 6), 3500.00, TipoContrato.CLT);
        Funcionario funcionario70 = new Funcionario("Vanessa", LocalDate.of(2003, 8, 19), 3600.00, TipoContrato.CLT);
        Funcionario funcionario71 = new Funcionario("Wagner", LocalDate.of(2004, 11, 22), 3700.00, TipoContrato.CLT);
        Funcionario funcionario72 = new Funcionario("Ximena", LocalDate.of(2005, 3, 7), 9160.00, TipoContrato.PJ);
        Funcionario funcionario73 = new Funcionario("Yago", LocalDate.of(2006, 6, 29), 3800.00, TipoContrato.CLT);
        Funcionario funcionario74 = new Funcionario("Zuleica", LocalDate.of(2007, 9, 10), 3900.00, TipoContrato.CLT);
        Funcionario funcionario75 = new Funcionario("Arthur", LocalDate.of(2008, 1, 18), 4000.00, TipoContrato.CLT);
        Funcionario funcionario76 = new Funcionario("Beatriz", LocalDate.of(2008, 3, 22), 4100.00, TipoContrato.CLT);
        Funcionario funcionario77 = new Funcionario("Cauã", LocalDate.of(2002, 2, 11), 4200.00, TipoContrato.CLT);
        Funcionario funcionario78 = new Funcionario("Diana", LocalDate.of(2003, 5, 28), 9200.00, TipoContrato.PJ);
        Funcionario funcionario79 = new Funcionario("Emanuel", LocalDate.of(2004, 8, 16), 4300.00, TipoContrato.CLT);
        Funcionario funcionario80 = new Funcionario("Flavia", LocalDate.of(2005, 10, 9), 4400.00, TipoContrato.CLT);
        Funcionario funcionario81 = new Funcionario("Guilherme", LocalDate.of(2006, 12, 1), 4500.00, TipoContrato.CLT);
        Funcionario funcionario82 = new Funcionario("Hellen", LocalDate.of(2007, 6, 14), 4600.00, TipoContrato.CLT);
        Funcionario funcionario83 = new Funcionario("Ian", LocalDate.of(2008, 2, 7), 4700.00, TipoContrato.CLT);
        Funcionario funcionario84 = new Funcionario("Jessica", LocalDate.of(2002, 4, 24), 4800.00, TipoContrato.CLT);
        Funcionario funcionario85 = new Funcionario("Lucas", LocalDate.of(2003, 7, 31), 4900.00, TipoContrato.CLT);
        Funcionario funcionario86 = new Funcionario("Manuela", LocalDate.of(2004, 10, 19), 5000.00, TipoContrato.CLT);
        Funcionario funcionario87 = new Funcionario("Nathan", LocalDate.of(2005, 12, 8), 5100.00, TipoContrato.CLT);
        Funcionario funcionario88 = new Funcionario("Orlando", LocalDate.of(2006, 3, 26), 5200.00, TipoContrato.CLT);
        Funcionario funcionario89 = new Funcionario("Priscila", LocalDate.of(2007, 5, 15), 5300.00, TipoContrato.CLT);
        Funcionario funcionario90 = new Funcionario("Ricardo", LocalDate.of(2008, 4, 3), 5400.00, TipoContrato.CLT);


        empresa1.adicionarFuncionario(funcionario1);
        empresa2.adicionarFuncionario(funcionario2);
        empresa1.adicionarFuncionario(funcionario3);
        empresa2.adicionarFuncionario(funcionario4);
        empresa1.adicionarFuncionario(funcionario5);
        empresa2.adicionarFuncionario(funcionario6);
        empresa1.adicionarFuncionario(funcionario7);
        empresa2.adicionarFuncionario(funcionario8);
        empresa1.adicionarFuncionario(funcionario9);
        empresa2.adicionarFuncionario(funcionario10);
        empresa1.adicionarFuncionario(funcionario11);
        empresa2.adicionarFuncionario(funcionario12);
        empresa1.adicionarFuncionario(funcionario13);
        empresa2.adicionarFuncionario(funcionario14);
        empresa1.adicionarFuncionario(funcionario15);
        empresa2.adicionarFuncionario(funcionario16);
        empresa1.adicionarFuncionario(funcionario17);
        empresa2.adicionarFuncionario(funcionario18);
        empresa1.adicionarFuncionario(funcionario19);
        empresa2.adicionarFuncionario(funcionario20);
        empresa1.adicionarFuncionario(funcionario21);
        empresa2.adicionarFuncionario(funcionario22);
        empresa1.adicionarFuncionario(funcionario23);
        empresa2.adicionarFuncionario(funcionario24);
        empresa1.adicionarFuncionario(funcionario25);
        empresa2.adicionarFuncionario(funcionario26);
        empresa1.adicionarFuncionario(funcionario27);
        empresa2.adicionarFuncionario(funcionario28);
        empresa1.adicionarFuncionario(funcionario29);
        empresa2.adicionarFuncionario(funcionario30);
        empresa1.adicionarFuncionario(funcionario31);
        empresa2.adicionarFuncionario(funcionario32);
        empresa1.adicionarFuncionario(funcionario33);
        empresa2.adicionarFuncionario(funcionario34);
        empresa1.adicionarFuncionario(funcionario35);
        empresa2.adicionarFuncionario(funcionario36);
        empresa1.adicionarFuncionario(funcionario37);
        empresa2.adicionarFuncionario(funcionario38);
        empresa1.adicionarFuncionario(funcionario39);
        empresa2.adicionarFuncionario(funcionario40);
        empresa1.adicionarFuncionario(funcionario41);
        empresa2.adicionarFuncionario(funcionario42);
        empresa1.adicionarFuncionario(funcionario43);
        empresa2.adicionarFuncionario(funcionario44);
        empresa1.adicionarFuncionario(funcionario45);
        empresa2.adicionarFuncionario(funcionario46);
        empresa1.adicionarFuncionario(funcionario47);
        empresa2.adicionarFuncionario(funcionario48);
        empresa1.adicionarFuncionario(funcionario49);
        empresa2.adicionarFuncionario(funcionario50);
        empresa1.adicionarFuncionario(funcionario51);
        empresa2.adicionarFuncionario(funcionario52);
        empresa1.adicionarFuncionario(funcionario53);
        empresa2.adicionarFuncionario(funcionario54);
        empresa1.adicionarFuncionario(funcionario55);
        empresa2.adicionarFuncionario(funcionario56);
        empresa1.adicionarFuncionario(funcionario57);
        empresa2.adicionarFuncionario(funcionario58);
        empresa1.adicionarFuncionario(funcionario59);
        empresa2.adicionarFuncionario(funcionario60);
        empresa1.adicionarFuncionario(funcionario61);
        empresa2.adicionarFuncionario(funcionario62);
        empresa1.adicionarFuncionario(funcionario63);
        empresa2.adicionarFuncionario(funcionario64);
        empresa1.adicionarFuncionario(funcionario65);
        empresa2.adicionarFuncionario(funcionario66);
        empresa1.adicionarFuncionario(funcionario67);
        empresa2.adicionarFuncionario(funcionario68);
        empresa1.adicionarFuncionario(funcionario69);
        empresa2.adicionarFuncionario(funcionario70);
        empresa1.adicionarFuncionario(funcionario71);
        empresa2.adicionarFuncionario(funcionario72);
        empresa1.adicionarFuncionario(funcionario73);
        empresa2.adicionarFuncionario(funcionario74);
        empresa1.adicionarFuncionario(funcionario75);
        empresa2.adicionarFuncionario(funcionario76);
        empresa1.adicionarFuncionario(funcionario77);
        empresa2.adicionarFuncionario(funcionario78);
        empresa1.adicionarFuncionario(funcionario79);
        empresa2.adicionarFuncionario(funcionario80);
        empresa1.adicionarFuncionario(funcionario81);
        empresa2.adicionarFuncionario(funcionario82);
        empresa1.adicionarFuncionario(funcionario83);
        empresa2.adicionarFuncionario(funcionario84);
        empresa1.adicionarFuncionario(funcionario85);
        empresa2.adicionarFuncionario(funcionario86);
        empresa1.adicionarFuncionario(funcionario87);
        empresa2.adicionarFuncionario(funcionario88);
        empresa1.adicionarFuncionario(funcionario89);
        empresa2.adicionarFuncionario(funcionario90);

        List<Empresa> empresas = List.of(empresa1, empresa2);

        System.out.println("Filtro");

        List<Funcionario> funcionarios = DepartamentoPessoal.filtrarSalario(empresas);

        for (Funcionario f : funcionarios)
            System.out.println(f.getNome());
        System.out.println();

        System.out.println("Soma de Pares");

        List<Integer> pares = List.of(1, 2, 3, 4, 5, 6);
        System.out.println("Mistura. Esperado 12, obtido: " + DepartamentoPessoal.somarPares(pares));


        System.out.println();

        System.out.println("30 maiores salários");

        List<String> maiores = DepartamentoPessoal.maioresSalariosCltJovens(empresas);
        for (String linha : maiores)
            System.out.println(linha);

    }
}
