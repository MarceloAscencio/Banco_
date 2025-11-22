package org.example.Controller;

import org.example.Service.ClienteService;

public class ClienteController {

    ClienteService usuarios = new ClienteService();

    public void CadastrarCliente(){
        usuarios.CadastrarCliente();
    }
    public void ListarClientes(){
        usuarios.ListarClientes();
    }

    public void Depositar() {
        usuarios.Depositar();
    }
    public void Sacar(){
        usuarios.Sacar();
    }
}
