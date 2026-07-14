import java.util.Scanner;
class Personagem {
    int hp;
    int forca;
    String nome;
    public Personagem(String nome, Int hp, Int força);{
        this.nome = nome;
        this.hp = hp;
        this.forca = forca;
    }
}
    public void atacar(Personagem alvoPersonagem){
        System.out.println("\n⚔️​" + this.nome + " ataca " + alvoPersonagem.nome + " com força de " + this.forca + "!");

        
        alvoPersonahem.hp = alvoPersonagem.hp = this.força;

        System.out.println(​"🩸​ " + alvoPersonagem.nome + " Perdeu " +this.forca+ " de HP. (HP Restante: " + alvoPersonagem+").");


        
    }


}

public class PraticaRPG {

    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);
        System.out.println("============================");
        System.out.println("BEM VINDO A ARENA ESTELAR");
        System.out.println("============================");

        System.out.println("Digite o nome do seu Personagem: ");
        String nomeHeroi = leitor.nextLine();

        Personagem heroi = new Personagem(nomeHeroi, hp:100, forca:50);
        Personagem monstro = new Personagem(nome: "Dracula", hp:60, forca: 15);

        System.out.println("\n Um " + monstro.nome + " apareceu! Prapare-se para a chibata!")
        while (heroi.hp > 0 && monstro.hp > 0){
            System.out.println("--- SEU TURNO ---");
            System.out.println("1 - ATACAR COM ESPADA");
            System.out.println("2 - GRITAR PARA INTIMIDAR");
            System.out.println("Sua ação: ");
            int acao = leitor.nextLine();
        }
        
    }
}



