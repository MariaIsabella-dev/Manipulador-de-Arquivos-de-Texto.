//FILHA (SUBCLASSE)

//Recomendo primeiramente a leitura da classe MenuAbstract.java, para depois ler essa, facilita o entendimento

//identifica em qual pacote a classe está
package view;

//chama todas as bibliotecas e classes que, serão e deverão ser utilizadas
import model.Pessoa;
import repository.PessoaRepository;

/*
    Já temos aqui um ótimo exemplo de HERANÇA, em "extends", o código extende a classe "MenuAbstract"
    para a classe "Menu", assim herdando da classe PAI (MenuAbstract), tudo que há nela, para que assim
    seja possível utilizar tudo que está nela dentro da classe FILHA (Menu)
*/
public class Menu extends MenuAbstract {
    //Declara a classe PessoaRepository.java como privada e com o nome de "repository"
    private PessoaRepository repository;

    //Mesma coisa do método Pessoa em Pessoa.java
    public Menu(PessoaRepository repository) {
        this.repository = repository;
    }

    /*
        Override é um comentário que indica que os métodos irão sobrescrever outros
        Os métodos que virão a seguir, que se encontram na subclasse Menu.java
        irão sobrepor os que estão na superclasse MenuAbstract.java
    */
    @Override 
    public void cadastrar() {
        exibirCabecalho("Cadastro de Pessoas"); //Sobrescreve o "exibirCabecalho"
        String nome = lerEntrada("🤓 Digite o nome: "); //Sobrescreve o "lerEntrada"
        repository.salvar(new Pessoa(nome)); //Sobrescreve o "salvar" com outra classe (bagulho chato)
        System.out.println("✅ Salvo com sucesso!"); 
    }

    public void consultar() {
        exibirCabecalho("Consulta de Nomes");
        if (repository.listarTodos().isEmpty()) { //Verifica se a lista está vazia
            System.out.println("A lista está vazia.");
        } else {
            //Declara a classe Pessoa como p, utiliza o operador ":" para percorrer a lista usando o método que retorna a lista
            for (Pessoa p : repository.listarTodos()) {
                System.out.println("👤 Nome: " + p.getNome());
            }
        }
    }

    public void alterar() {
        exibirCabecalho("Alterar Nome");

        String nomeAntigo = lerEntrada("Digite o nome que deseja alterar: ");
        //Sobrescreve o "lerEntrada" e armazena o valor digitado pelo usuário na variável "nomeAntigo"

        Pessoa pessoa = repository.buscarPorNome(nomeAntigo);
        /*
            Sobrescreve o "buscarPorNome" e armazena o valor digitado pelo usuário (nomeAntigo)
            na variável "pessoa" do tipo Pessoa, assim podendo armazenar na lista futuramente, já que a
            lista/array só pode armazenar dados do tipo Pessoa
        */
        
        if (pessoa != null) { //Verifica se o valor digitado pelo usuário é nulo
            String novoNome = lerEntrada("Digite o novo nome para '" + nomeAntigo + "': ");

            pessoa.setNome(novoNome);
            // Define (set) que o valor de "nome" (lá em Pessoa.java) será o mesmo de "novoNome"

            System.out.println("✅ Nome atualizado com sucesso!");
        } else {
            System.out.println("❌ Pessoa não encontrada.");
        }
    }

    public void deletar() {
        exibirCabecalho("Deletar Nome");
        String nomeParaDeletar = lerEntrada("Digite o nome que deseja excluir: ");

        boolean removido = repository.deletar(nomeParaDeletar);
        //Sobrescreve o "nome", do método "deletar", com o valor de "nomeParaDeletar"
        //Como deletar é um método boolean, então para ser armazenado, deverá ser armazenado em uma variável boolean

        if (removido) { //Verifica se "removido" é verdadeiro (TRUE) ou falso (FALSE)
            System.out.println("🗑️ Nome removido com sucesso!");
        } else {
            System.out.println("❌ Pessoa não encontrada.");
        }
    }

    /*
        Nossa parte
    */

    @Override
    public void exibirMenu() {
        int op = 0; //Declara uma variável do tipo inteiro, com um valor inicialmente zerado
        while (op != 5) { //Enquanto "op" for diferente de "5" (opção "SAIR"), o programa continuará rodando
            System.out.println("\n1: CADASTRAR | 2: CONSULTAR | 3: ALTERAR | 4: DELETAR | 5: SAIR");
            System.out.print("Escolha uma opção: ");
            op = lerOpcao(); //Armazena o valor digitado pelo usuário no método "lerOpcao()", e posteriormente em "op"

            switch (op) { //Escolhe "op"
                case 1: cadastrar(); break; //Caso "op" seja igual a "1", executa "cadastrar()"
                case 2: consultar(); break; //Caso "op" seja igual a "2", executa "cadastrar()"
                case 3: alterar(); break; //Caso "op" seja igual a "3", executa "cadastrar()"
                case 4: deletar(); break; //Caso "op" seja igual a "4", executa "cadastrar()"
                case 5: System.out.println("Saindo..."); break; //Caso "op" seja igual a "5", o programa é encerrado
                default: System.out.println("⚠️ Opção inválida!"); break; //Caso "op" seja maior que "5", acusará "Opção Inválida"
            }
        }
    }
}