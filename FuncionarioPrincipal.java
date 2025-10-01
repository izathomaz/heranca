package heranca;

public class FuncionarioPrincipal {

	public static void main(String[] args) {

		Funcionario funcionario = new Funcionario("Joana Souza", "111.222.333-44", 6.400, "secretária", "agendamentos");
		System.out.println("\nFuncionário: ");
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("CPF: " + funcionario.getCpf());
		System.out.println("Salario: " + funcionario.getSalario());
		System.out.println("Cargo: " + funcionario.getCargo());
		System.out.println("Departamento: " + funcionario.getDepartamento());

		// criando atendente
		Atendente atendente = new Atendente("Jaqueline", "11.222.333-44", 2.400, "atendente", "atendimento", 400);
		System.out.println("\nAtendente: ");
		System.out.println("Nome: " + atendente.getNome());
		System.out.println("CPF: " + atendente.getCpf());
		System.out.println("Salario: " + atendente.getSalario());
		System.out.println("Cargo: " + atendente.getCargo());
		System.out.println("Departamento: " + atendente.getDepartamento());
		System.out.println("Ajuda de Custos: " + atendente.getAjudaDeCusto());

		// criando gerente
		Gerente gerente = new Gerente("João da Silva", "333.333.333-33", 4.500, "Gerente", "Convenio medico", "transporte", 500);
		System.out.println("Nome: " + gerente.getNome());
		System.out.println("CPF: " + gerente.getCpf());
		System.out.println("Salario: " + gerente.getSalario());
		System.out.println("Cargo: " + gerente.getCargo());
		System.out.println("Departamento: " + gerente.getDepartamento());
		System.out.println("Beneficios: " + gerente.getBeneficios());
		System.out.println("Premiação: " + gerente.getPremiacao());

	}
}
