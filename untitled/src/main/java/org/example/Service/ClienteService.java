package org.example.Service;

import org.example.Dominio.ClienteDominio;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClienteService {

    Scanner scanner = new Scanner(System.in);
    List<ClienteDominio> usuarios = new ArrayList<>();


    public List<ClienteDominio> CadastrarCliente(){
        System.out.println("Digite o numero da conta: ");
        int numeroConta = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Digite seu nome: ");
        String nomeCliente = scanner.nextLine();



        usuarios.add(new ClienteDominio(numeroConta,nomeCliente));
        return usuarios;
    }

    public void ListarClientes(){

        for(ClienteDominio busca : usuarios){
            System.out.println(busca.toString());
        }

    }
    public List<ClienteDominio> Depositar(){
        boolean encontrado = false;
        System.out.println("Digite o numero da conta para depositar: ");
        int numDeposito = scanner.nextInt();
        System.out.println("Tamnho da lista é: " +usuarios.size());
        for(int i = 0; i<usuarios.size();i++){
            if(numDeposito == usuarios.get(i).getNumConta()){
                encontrado =  true;
                System.out.println("Qual valor do deposito: ");
                float valorDeposito = scanner.nextFloat();
                float valorFinal = usuarios.get(i).getSaldo() + valorDeposito;
                usuarios.get(i).setSaldo(valorFinal);
                System.out.println("Deposito realizado com sucesso!");

            }
        }
        if(encontrado == false){
            System.out.println("Cliente não encontrado");
        }


        return usuarios;
    }

    public List<ClienteDominio> Sacar() {
        boolean encontrado = false;
        boolean disponivel = false;
        System.out.println("Digite numero da conta para sacar: ");
        int numsaque = scanner.nextInt();

        for(int i=0;i<usuarios.size();i++){
            if(numsaque == usuarios.get(i).getNumConta()){
                encontrado = true;
                System.out.println("Qual valor quer sacar: ");
                float valorsaque = scanner.nextFloat();
                if(usuarios.get(i).getSaldo() > valorsaque){
                    disponivel = true;
                    float valorFinal = usuarios.get(i).getSaldo() - valorsaque;
                    usuarios.get(i).setSaldo(valorFinal);
                }
            }
        }
        if(!encontrado){
            System.out.println("Cliente não encontrado");
        } else if (!disponivel) {
            System.out.println("Valor indisponivel para sacar");
        }else{
            System.out.println("Saque realizado com Sucesso!!!");
        }

        return usuarios;
    }
}
