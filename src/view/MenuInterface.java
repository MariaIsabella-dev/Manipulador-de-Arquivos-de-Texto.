//INTERFACE

//identifica em qual pacote a classe está
package view;

//CONTRATO
public interface MenuInterface {
    void exibirMenu(); //Cria o método 
    void cadastrar(); //Cria outro método
}

/*
    Esses métodos são criados aqui, implementados em "MenuAbstract.java"
    (public abstract class MenuAbstract implements MenuInterface),
    porém somente utilizados na classe filha, em "Menu.java", que extende a classe pai "MenuAbstract.java"
    (public class Menu extends MenuAbstract),
    É obrigatório que os métodos declarados aqui, sejam criados futuramente em outra classe, nesse caso,
    em "Menu.java"

    Alguns pontos interessantes:
        Padronização: Garante que qualquer menu criado no sistema tenha o mesmo
        conjunto de funcionalidades (exibirMenu() e cadastrar()).

        Polimorfismo: Permite que você trate diferentes tipos de menu da mesma forma,
        usando a interface MenuInterface como tipo, facilitando a manutenção e expansão do código.
*/