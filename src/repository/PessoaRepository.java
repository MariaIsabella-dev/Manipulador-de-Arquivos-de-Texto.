//identifica em qual pacote a classe está
package repository;

//chama todas as bibliotecas e classes que, serão e deverão ser utilizadas
import model.Pessoa;
import java.util.ArrayList;
import java.util.List;

//declara e identifica a classe
public class PessoaRepository {
    //Instância da lista
    private List<Pessoa> listaPessoas = new ArrayList<>();
    /*
        --private--
        A lista é declarada como privada, para que só possa ser acessada na própria classe, encapsulando
        os dados impedindo que sejam acessados por classes externas

        --List<Pessoa> listaPessoas--
        Declara uma váriavel chamada "listaPessoas" como uma interface List, que só armazena objetos do
        tipo "Pessoa", ou seja os valores que forem armazenados dentro da LISTA (List) SÓ podem ser os
        que forem declarados como Pessoa (classe Pessoa.java).
        Esse é um exemplo de Polimorfismo, quando se usa List do lado esquerdo, é uma boa prática para
        mais flexibilidade, permitindo que futuramente o ArrayList possa ser alterado sem quebrar tudo.

        --= new ArrayList<>()--
        O ArrayList em si, é uma implementação de List, que funciona como um array(vetor) redimensionável
        para que assim, os elementos dentro do vetor possam ser alterados ou removidos de forma dinâmica.
        Um vetor ou array, é um espaço para armazenar um número FIXO de valores do mesmo tipo em
        posições da memória, já o ArrayList faz a mesma coisa, porém o tamanho é FLEXISSÍVEL
    */

    public void salvar(Pessoa pessoa) {
        //Adiciona(add) "pessoa" dentro da lista (listaPessoas). "pessoa" é do tipo Pessoa, então pode ser armazenado
        listaPessoas.add(pessoa);
    }

    //Cria um método do tipo List que retorna a própria lista
    public List<Pessoa> listarTodos() {
        return listaPessoas;
    }

    //Cria um método do tipo boolean que retorna verdadeiro ou falso para deletado
    public boolean deletar(String nome) {
        return listaPessoas.removeIf(p -> p.getNome().equalsIgnoreCase(nome));
        /*
            O "removeIf" significa literalmente RemoverSe, ou seja, se a condição dentro de "()" for
            verdadeira, retornará TRUE, e se for falso retornará FALSE, por isso o método é declarado
            como boolean.
            
            --listaPessoas.removeIf--
            Percorre todo o Array, toda a lista, verificando se a condição dentro dos parenteses (), é 
            verdadeira (TRUE) ou falsa (FALSE).

            --(p -> p.getNome().equalsIgnoreCase(nome))--
            A condição compara (->) "p" com o "getNome()" ignorando (equalsIgnoreCase(nome)) quaisquer
            diferenças entre letras maiúsculas e minúsculas, sendo "(nome)" a variável/atributo que
            armazena o valor (lá em Pessoa.java) dado pelo usuário em Menu.java, assim realizando de
            forma segura e prática a comparação entre valores.

            Ou seja, se "p" tiver o mesmo valor de p.getNome (independete de letras maiúsculas e 
            minúsculas), o valor será removido de nome e consequentemente da lista (array)
        */
    }

    // Método para buscar uma pessoa específica (auxilia na alteração)
    public Pessoa buscarPorNome(String nome) {
        //Declara a Classe Pessoa.java como "p", e utiliza o operador ":" para percorrer toda a lista
        for (Pessoa p : listaPessoas) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }
}