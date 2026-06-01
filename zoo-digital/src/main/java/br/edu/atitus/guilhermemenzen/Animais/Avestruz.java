package br.edu.atitus.guilhermemenzen.Animais;
import br.edu.atitus.guilhermemenzen.zoo_digital.especies.Ave;
import br.edu.atitus.guilhermemenzen.zoo_digital.comportamentos.Corrida;
public class Avestruz extends Ave implements Corrida {
    public Avestruz(String nome, int idade) { super(nome, idade, "Avestruz"); }
    @Override public void emitirSom() { System.out.println("Som de tambor abafado."); }
    @Override public void comer() { System.out.println("Avestruz esta comendo plantas e sementes."); }
    @Override public void correr() { System.out.println("Avestruz esta correndo em alta velocidade."); }
}