package br.edu.atitus.guilhermemenzen.Animais;

import br.edu.atitus.guilhermemenzen.zoo_digital.especies.Mamifero;
import br.edu.atitus.guilhermemenzen.zoo_digital.comportamentos.*;
public class Cachorro extends Mamifero implements Corrida, Predacao {
    public Cachorro(String nome, int idade) { super(nome, idade, "Cachorro"); }
    @Override public void emitirSom() { System.out.println("Au au!"); }
    @Override public void comer() { System.out.println(getNome() + " esta comendo racao de cachorro."); }
    @Override public void correr() { System.out.println(getNome() + " esta correndo atras da bola."); }
    @Override public void cacar() { System.out.println(getNome() + " esta cacando a meia que roubou."); }
}