/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author alan_
 */
public class Administrativo extends Funcionario {
    String setor;
    double bonusDesempenho;

    public Administrativo (String setor, double bonusDesempenho, String nome, String cpf, double salarioBase) throws Exception {
        super (nome, cpf, salarioBase);
        this.setor = setor;
        this.bonusDesempenho = bonusDesempenho;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public double getBonusDesempenho() {
        return bonusDesempenho;
    }

    public void setBonusDesempenho(double bonusDesempenho) {
        this.bonusDesempenho = bonusDesempenho;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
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
        return super.toString() + "Administrativo" + "setor=" + setor + ", bonusDesempenho=" + bonusDesempenho;
    }
}
