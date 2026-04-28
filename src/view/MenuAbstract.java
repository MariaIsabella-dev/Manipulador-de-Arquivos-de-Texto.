//PAI (SUPERCLASSE)

/*
    Essa classe em si, tem o objetivo de criar métodos ABSTRATOS, que propositalmente serão sobrepostos
    futuramente em subclasses, neste caso, sobreposto em Menu.java. Também tem como objetivo criar
    métodos CONCRETOS, que podeão ser reutilizados em todas as classes filhas, evitando repetição
    Essa classe não poderá ser instanciada diretamente por ser uma classe ABSTRATA (abstract class), 
*/

//identifica em qual pacote a classe está
package view;

//chama todas as bibliotecas e classes que, serão e deverão ser utilizadas
import java.util.Scanner;

//Aqui a classe abstrata assume a responsabilidade de IMPLEMENTAR parte da classe "MenuInterface"
//deixando métodos específicos para as classes filhas (concretas), que herdarão dessa classe pai
public abstract class MenuAbstract implements MenuInterface {

    protected Scanner scanner = new Scanner(System.in);
    //Acessível somente dentro do mesmo pacote (view) por ser "protected"

    public String lerEntrada(String mensagem) { //Criação do método
        System.out.println(mensagem); //Exibe na tela a variável mensagem declarada como parâmetro (será substituído na classe Menu.java)
        return scanner.nextLine(); //Lê a linha digitada pelo usuário e retorna para o método, assim armazenando o valor na variável
    }

    // Retorna a opção digitada e limpa o buffer
    public int lerOpcao() {
        try {
            int op = scanner.nextInt();
            /*
                Cria uma variável "op" que armazena a entrada do usuário.

                Pode ser um pouco complicado de entender, visto que não há nenhum "System.out.println"
                para escrever o que o usuário irá digitar, mas esse método tem como objetivo otimizar
                trabalho e tempo, por exemplo, vamos supor que numa classe filha desta aqui, queiramos
                ler a entrada do usuário e armazená-la em uma variável, seja lá por qual motivo,
                então ao invés de fazermos:

                System.out.println("Digite um valor: ");
                int op = scanner.nextInt();
                scanner.nextLine();


                Simplesmente faríamos:

                System.out.println("Digite um valor: ");
                int op = lerOpcao();
            */

            scanner.nextLine(); //Limpa a linha
            return op; //Retorna o valor que o usuário digitou
        } catch (Exception e) {
            scanner.nextLine(); //Limpa o erro
            return -1; //Retorna um valor inexistente no array

            /*
                Novamente facilitando a vida, o método ajuda a previnir erros, poupando ainda mais
                trabalho, ao invés de escrevermos esse método de 7 linhas 5 vezes (35 linhas),
                somente chamamos o método(1 linha) após o print(+1 linha), 5 vezes (10 linhas),
                ou seja, com esse método é possível poupar muito esforço e tempo
            */
        }
    }

    public void exibirCabecalho(String titulo) {
        System.out.println("\n(●'◡'●)=========================(❁´◡`❁)");
        System.out.println("         " + titulo.toUpperCase()); //Converte todas as letras para MAIÚSCULAS
        System.out.println("(●'◡'●)=========================(❁´◡`❁)");
    }
}