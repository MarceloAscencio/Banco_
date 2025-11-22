package org.example.Controller;

import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);
    ClienteController cliente = new ClienteController();

    public void Menu(){
        System.out.println("Escolha opcao:\n1 - Cadastrar Cliente\n2 - Listar Clientes\n3 - Depositar\n4 - Sacar\n5 - sair");
        int op = scanner.nextInt();
        while(op != 5){
            if (op == 1){
                cliente.CadastrarCliente();
            }
            if(op == 2){
                cliente.ListarClientes();
            }
            if(op == 3){
                cliente.Depositar();
            }
            if(op == 4){
                cliente.Sacar();
            }
            System.out.println("Escolha opcao:\n1 - Cadastrar Cliente\n2 - Listar Clientes\n3 - Depositar\n4 - Sacar\n5 - sair");             op = scanner.nextInt();
        }


    }
}
