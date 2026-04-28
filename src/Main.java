//PRINCIPAL | MAIN

//chama todas as bibliotecas e classes que, serão e deverão ser utilizadas
import view.Menu;
import repository.PessoaRepository;

//declara e identifica a classe
public class Main {
    public static void main(String[] args) { //Main
        //Declara a classe "PessoaRepository.java" como "repository"
        PessoaRepository repository = new PessoaRepository();

        //Declara a classe "Menu.java" como "menuPrincipal.java" e injeta o repositório dentro dela
        Menu menuPrincipal = new Menu(repository); 

        System.out.println("🚀 Sistema Iniciado...");

        //Chama o método "exibirMenu()" da classe "Menu.java"
        menuPrincipal.exibirMenu();

        System.out.println("👋 Programa finalizado.");
    }
}