package br.edu.atitus.guilhermemenzen.especies;
import org.apache.commons.lang3.StringUtils;
public abstract class Animal {
    private String nome;
    private int idade;
    private String especie;
    public static int contador = 0;
    public Animal(String nome, int idade, String especie) {
        this.nome = StringUtils.capitalize(nome);
        this.idade = idade;
        this.especie = especie;
        contador++;
    }
    public abstract void emitirSom();
    public void comer() {
        System.out.println(this.nome + " esta comendo.");
    }
    public final void comer(String alimento) {
        System.out.println(this.nome + " esta comendo " + alimento + ".");
    }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = StringUtils.capitalize(nome); }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
}