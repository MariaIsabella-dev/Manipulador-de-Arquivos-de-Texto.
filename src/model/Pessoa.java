//identifica em qual pacote a classe está
package model;

//declara e identifica a classe
public class Pessoa {
    //Cria um atributo privado, do tipo String, chamado nome
    private String nome;

    //Cria um método chamado Pessoa, com uma váriavel String de parâmetro denominada "nome"
    public Pessoa(String nome) {
        //Especifica que ESSE (this) ATRIBUTO (nome) é igual a VARIÁVEL (nome)
        this.nome = nome;

        /*
            O método armazena um texto dentro de uma váriavel "nome", essa váriavel, que foi definida
            como parâmetro, é armazenada dentro do atributo (declarado na linha 7) utilizando o THIS,
            com essa linha de comando, agora o método tem o atributo de parâmetro, assim quando o
            método for chamado, estará automaticamente utilizando o atributo "nome"
        */
    }

    //Getters and Setters
    /*
        Os Getters and Setters são responsáveis por possibilitarem o acesso de atributos privados fora
        da própria classe, servindo como métodos de segurança, praticidade e organização.
        O get (getNome) será responsável por PEGAR (get) o atributo, basicamente ele retorna o que já
        está definido no mesmo.
        O set (setNome) será responsável por DEFINIR (set) o que tem dentro do atributo, basicamente
        ele faz a mesma coisa que o método Pessoa declarado acima.
    */
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}