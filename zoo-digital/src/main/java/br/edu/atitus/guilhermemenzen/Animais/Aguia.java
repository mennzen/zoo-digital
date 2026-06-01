package br.edu.atitus.guilhermemenzen.Animais;
import br.edu.atitus.guilhermemenzen.especies.Ave;
import br.edu.atitus.guilhermemenzen.comportamentos.*;
public class Aguia extends Ave implements Voo, Predacao {
    public Aguia(String nome, int idade) { super(nome, idade, "Aguia"); }
    @Override public void emitirSom() { System.out.println("Grito agudo."); }
    @Override public void comer() { System.out.println(getNome() + " esta despedacando a carne."); }
    @Override public void voar() { System.out.println(getNome() + " esta planando em altas altitudes."); }
    @Override public void cacar() { System.out.println(getNome() + " esta cacando uma lebre de cima."); }
}