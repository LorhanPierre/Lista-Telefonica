package org.example.app;

import org.example.dao.ContatoDAO;
import org.example.model.Contato;
import org.example.util.Utils;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        inicio();
    }
    public static void inicio(){

        boolean sair = true;

        while(sair){
            System.out.println("1. Cadastrar contato\n" +
                    "2. Listar todos os contatos cadastrados.\n" +
                    "3. Buscar contato por nome.\n" +
                    "4. Atualizar dados de um contato (telefone, email, observação).\n" +
                    "5. Remover contato.\n" +
                    "6. Sair do sistema.");
            int opcao = input.nextInt();
            input.nextLine();

            switch(opcao){

                case 1:
                    cadastrarContato();
                    break;

                case 2:
                    listarContatos();
                    break;

                case 3:
                    buscarContatoPorNome();
                    break;
                case 6:
                    sair = false;
                    System.out.println("Tchau obrigado por utilizar o Sistema :)");
                    break;
            }
        }
    }

    public static void cadastrarContato(){

        System.out.println("------------Menu de Cadastro de Contatos--------------");

        System.out.println("Digite o nome do Contato: ");
        String nome = input.nextLine();

        System.out.println("Digite o telefone do contato:");
        String telefone = input.nextLine();

        System.out.println("Digite o email do contato:");
        String email = input.nextLine();

        System.out.println("Digite a observação sobre o contato:");
        String observacao = input.nextLine();

        var contato = new Contato(nome,email,telefone,observacao);
        var  contatoDAO = new ContatoDAO();
        try {
            contatoDAO.inserirContato(contato);
        }catch (SQLException e){
            System.err.println("Ocorreu um erro no banco de dados.");
            e.printStackTrace();
        }

    }

    public static void listarContatos(){

        System.out.println("------------Lista de Contatos--------------");

        List<Contato> contatos = new ArrayList<>();
        var contatoDAO = new ContatoDAO();

        try{
            contatos = contatoDAO.listarContatos();
        }catch(SQLException e){
            System.err.println("Erro ao listar contatos.");
            e.printStackTrace();
        }

        Utils.exibirContatos(contatos);

    }

    public static void buscarContatoPorNome(){
        System.out.println("------------Buscar contato por nome--------------");
        System.out.println("Digite o nome do contato:");
        String nome = input.nextLine();

        List<Contato> contatos = new ArrayList<>();

        try{
            var contatoDAO = new ContatoDAO();
            contatos = contatoDAO.BuscarContatosPorNome(nome);

        }catch (SQLException e){
            System.err.println("Ocorreu um erro no banco de dados.");
            e.printStackTrace();
        }
        Utils.exibirContatos(contatos);


    }
}