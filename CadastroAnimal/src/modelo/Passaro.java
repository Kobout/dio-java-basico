/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author alan_
 */
public class Passaro extends Animal {
    boolean capazDeVoar;

    public Passaro(boolean capazDeVoar, double peso, String nome, int idade) throws Exception {
        super(peso, nome, idade);
        this.capazDeVoar = capazDeVoar;
    }

    public boolean isCapazDeVoar() {
        return capazDeVoar;
    }

    public void setCapazDeVoar(boolean capazDeVoar) {
        this.capazDeVoar = capazDeVoar;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    @Override
    public String toString() {
        return super.toString() + ", capazDeVoar=" + capazDeVoar + ", Som: pipipi";
    }
}
