package heranca;

public class Principal {

	public static void main(String[] args) {

		// criando uma pessoa
		Pessoa pessoa = new Pessoa("João da Silva", "(11) 9999-9999");
		System.out.println("Pessoa: ");
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("Telefone: " + pessoa.getTelefone());

		// criando uma pessoa física
		PessoaFisica pessoaFisica = new PessoaFisica("João da Silva", "(11) 9999-9999", "111.222.333-44",
				"11.222.333-4");
		System.out.println("\nPessoa Física: ");
		System.out.println("Nome: " + pessoaFisica.getNome());
		System.out.println("Telefone: " + pessoaFisica.getTelefone());
		System.out.println("CPF: " + pessoaFisica.getCpf());
		System.out.println("RG: " + pessoaFisica.getRg());

		// criando uma pessoa jurídica
		PessoaJuridica pessoaJuridica = new PessoaJuridica("João da Silva", "(11) 9999-9999", "12.345.678/9001-23");
		System.out.println("\nPessoaJuridica: ");
		System.out.println("Nome: " + pessoaJuridica.getNome());
		System.out.println("Telefone: " + pessoaJuridica.getTelefone());
		System.out.println("CNPJ: " + pessoaJuridica.getCnpj());

	}

}
