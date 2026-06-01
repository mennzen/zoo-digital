package br.edu.atitus.guilhermemenzen.Animais.zoo_digital.animais;
import br.edu.atitus.guilhermemenzen.zoo_digital.especies.Mamifero;
import br.edu.atitus.guilhermemenzen.zoo_digital.comportamentos.*;
public class Gato extends Mamifero implements Corrida, Predacao {
    public Gato(String nome, int idade) { super(nome, idade, "Gato"); }
    @Override public void emitirSom() { System.out.println("Miau!"); }
    @Override public void comer() { System.out.println(getNome() + " esta comendo sache."); }
    @Override public void correr() { System.out.println(getNome() + " esta correndo pelo telhado."); }
    @Override public void cacar() { System.out.println(getNome() + " esta cacando um inseto."); }
}