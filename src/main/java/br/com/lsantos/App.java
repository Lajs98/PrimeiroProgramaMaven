package br.com.lsantos;

public class App {

    public static void main(String[] args) {

        Pessoa pessoa = new Pessoa();

        pessoa.setNome("Leví");
        pessoa.setIdade(27);

        System.out.println(pessoa.getNome());
        System.out.println(pessoa.getIdade());
    }
}