package org.example.util;

import org.example.model.Contato;

import java.util.List;

public class Utils {

    public static void exibirContatos(List<Contato> contatos){

        if(!contatos.isEmpty()){
            for(Contato contato : contatos){
                System.out.println("--------------------------------------");
                System.out.println("ID: " + contato.getId());
                System.out.println("Nome: " + contato.getNome());
                System.out.println("Telefone: " + contato.getTelefone());
                System.out.println("Email: " + contato.getEmail());
                System.out.println("Observação: " + contato.getObservacao());
                System.out.println("--------------------------------------");
            }
        }else{
            System.out.println("Nenhum contato encontrado.");
        }
    }
}
