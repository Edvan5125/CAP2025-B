package app;

public class PrimeiraClasse {
    public static void Main(String[] args) {
        Aluno ai = new Aluno();
        ai.setNome("Edvan");
        ai.setIdade(19);

        System.out.println(ai.getNome());
        System.out.println(ai.getIdade());
        System.out.println("Ola mundo");
    }
}