import java.util.Scanner;
public class Aluno {
    String nome;
    int matricula;
    double av1;
    double av2;
    int alteracao;
    public void calcularMedia(){
        double media = (av1 + av2)/2;
        System.out.println("Sua Media é: " +media);

        if (media >= 7){
            System.out.println("APROVADO!!!");
        }
        else if (media <7 && media >= 4){
                System.out.println("RECUPERAÇÃO!!!");
        }
        else {
            System.out.println("REPROVADO!!!");
        }
    }

    public static void main(String[] args) {
        Scanner notas = new Scanner(System.in);

        Aluno aluno = new Aluno();
        aluno.nome = "Pedro";
        aluno.matricula = 4180289;

        System.out.println("Digite sua nota da AV1: ");
        aluno.av1 = notas.nextDouble();

        System.out.println("Digite sua nota da AV2: ");
        aluno.av2 = notas.nextDouble();

        aluno.calcularMedia();

        System.out.println("Deseja alterar a nota: 1.SIM, 2.NAO");
        int alteracao = notas.nextInt();
        switch (alteracao){
            case 1:
                System.out.println("Digite nova nota AV1: ");
                aluno.av1 = notas.nextDouble();
                System.out.println("Digite sua nota da AV2: ");
                aluno.av2 = notas.nextDouble();
                aluno.calcularMedia();
                break;
            case 2:
                System.out.println("Programa finalizado!!!");
                break;
        }
    }
}
