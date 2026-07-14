import java.util.Scanner;
class Pessoa {
    String Nome;
    int Idade;

        public Pessoa (String Nome,int Idade) {
            this.Nome = Nome;
            this.Idade = Idade;

    }
}

    class Aluno extends Pessoa {
    String matricula;

        public Aluno (String Nome,int Idade, String matricula) {
            super(Nome,Idade);
            this.matricula = matricula;

    
    }
}

    public class AtividadeMatricula{
        public static void main(String[] args){
            Scanner scanner = new Scanner(System.in);
            System.out.print("Digite o nome do aluno: ");
        String Nome = scanner.nextLine();

        System.out.println("Digite a idade do aluno: ");
        int Idade = scanner.nextInt();

        scanner.nextLine();

        System.out.println("Digite a matricula do aluno: ");
        String matricula = scanner.nextLine();

        Aluno aluno = new Aluno(Nome, Idade, matricula);

        System.out.println("O nome do aluno é: " + aluno.Nome + ". A idade do aluno é " + aluno.Idade + ". E a matricula do aluno é: " + aluno.matricula + ".");
        scanner.close();
        }
        
    }











