package org.example.Dominio;

public class ClienteDominio {
    private int numConta;
    private String nomeTitular;
    private float saldo = 0;

    public ClienteDominio(int numConta, String nomeTitular){
        this.numConta = numConta;
        this.nomeTitular = nomeTitular;
    }

    public void setNumConta(int numConta){
        this.numConta = numConta;
    }
    public int getNumConta(){
        return numConta;
    }

    public void setNomeTitular(String nomeTitular){
        this.nomeTitular = nomeTitular;
    }
    public String getNomeTitular(){
        return nomeTitular;
    }

    public void setSaldo(float saldo){
        this.saldo = saldo;
    }
    public float getSaldo(){
        return saldo;
    }

    @Override
    public String toString() {
        return "Lista de Clientes:" + '\'' +
                "Numero da Conta: " + numConta + '\'' +
                ", Nome do Titular: '" + nomeTitular + '\'' +
                ", Saldo: " + saldo +
                '}';
    }
}
