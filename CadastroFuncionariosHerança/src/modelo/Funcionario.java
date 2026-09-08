/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author alan_
 */
public class Funcionario {
    public String nome;
    public String cpf;
    public double salarioBase;
    
    public Funcionario(String nome, String cpf, double salarioBase) throws Exception {
        setNome(nome);
        this.cpf = cpf;
        this.salarioBase = salarioBase;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws Exception {
        if ( nome.equals("")) throw new Exception ("Por favor, digite um nome.");
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String toString() {
        return "Funcionario{" + "nome=" + nome + ", cpf=" + cpf + ", salarioBase=" + salarioBase + '}';
    }
}
