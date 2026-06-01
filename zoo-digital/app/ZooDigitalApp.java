package br.edu.atitus.guilhermemenzen.zoo_digital.app;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import br.edu.atitus.guilhermemenzen.zoo_digital.especies.Animal;
import br.edu.atitus.guilhermemenzen.zoo_digital.animais.*;
import br.edu.atitus.guilhermemenzen.zoo_digital.comportamentos.*;
public class ZooDigitalApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Animal> animais = new ArrayList<>();
        int opcao = 0;
        while (opcao != 8) {
            System.out.println("\n--- Zoo Digital ---");
            System.out.println("1. Cadastrar Animal");
            System.out.println("2. Listar Todos Animais");
            System.out.println("3. Listar Animais Corredores");
            System.out.println("4. Listar Animais Nadadores");
            System.out.println("5. Listar Animais Voadores");
            System.out.println("6. Listar Animais Predadores");
            System.out.println("7. Exibir Total de Animais");
            System.out.println("8. Sair");
            System.out.print("Escolha: ");
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida.");
                continue;
            }
            switch(opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Idade: ");
                    int idade;
                    try {
                        idade = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Idade invalida.");
                        break;
                    }
                    System.out.println("Tipo (1.Cachorro 2.Gato 3.Golfinho 4.Leao 5.Cavalo 6.Pato 7.Pinguim 8.Aguia 9.Avestruz 10.PeixeMorcego 11.Traira 12.Tubarao 13.Salmao 14.Cobra 15.Tartaruga 16.Jacare 17.Iguana): ");
                    int tipo;
                    try {
                        tipo = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Tipo invalido.");
                        break;
                    }
                    Animal novoAnimal = null;
                    if(tipo == 1) novoAnimal = new Cachorro(nome, idade);
                    else if(tipo == 2) novoAnimal = new Gato(nome, idade);
                    else if(tipo == 3) novoAnimal = new Golfinho(nome, idade);
                    else if(tipo == 4) novoAnimal = new Leao(nome, idade);
                    else if(tipo == 5) novoAnimal = new Cavalo(nome, idade);
                    else if(tipo == 6) novoAnimal = new Pato(nome, idade);
                    else if(tipo == 7) novoAnimal = new Pinguim(nome, idade);
                    else if(tipo == 8) novoAnimal = new Aguia(nome, idade);
                    else if(tipo == 9) novoAnimal = new Avestruz(nome, idade);
                    else if(tipo == 10) novoAnimal = new PeixeMorcego(nome, idade);
                    else if(tipo == 11) novoAnimal = new Traira(nome, idade);
                    else if(tipo == 12) novoAnimal = new Tubarao(nome, idade);
                    else if(tipo == 13) novoAnimal = new Salmao(nome, idade);
                    else if(tipo == 14) novoAnimal = new Cobra(nome, idade);
                    else if(tipo == 15) novoAnimal = new Tartaruga(nome, idade);
                    else if(tipo == 16) novoAnimal = new Jacare(nome, idade);
                    else if(tipo == 17) novoAnimal = new Iguana(nome, idade);

                    if(novoAnimal != null) {
                        animais.add(novoAnimal);
                        System.out.println("Animal cadastrado.");
                    } else {
                        System.out.println("Tipo inexistente.");
                    }
                    break;
                case 2:
                    for(Animal a : animais) {
                        System.out.println("Nome: " + a.getNome() + " | Idade: " + a.getIdade() + " | Especie: " + a.getEspecie());
                        a.emitirSom();
                        a.comer();
                    }
                    break;
                case 3:
                    for(Animal a : animais) {
                        if(a instanceof Corrida) {
                            System.out.println("Corredor: " + a.getNome());
                            ((Corrida) a).correr();
                        }
                    }
                    break;
                case 4:
                    for(Animal a : animais) {
                        if(a instanceof Nado) {
                            System.out.println("Nadador: " + a.getNome());
                            ((Nado) a).nadar();
                        }
                    }
                    break;
                case 5:
                    for(Animal a : animais) {
                        if(a instanceof Voo) {
                            System.out.println("Voador: " + a.getNome());
                            ((Voo) a).voar();
                        }
                    }
                    break;
                case 6:
                    for(Animal a : animais) {
                        if(a instanceof Predacao) {
                            System.out.println("Predador: " + a.getNome());
                            ((Predacao) a).cacar();
                        }
                    }
                    break;
                case 7:
                    System.out.println("Total de animais registrados na classe: " + Animal.contador);
                    break;
                case 8:
                    System.out.println("Sistema encerrado.");
                    break;
                default:
                    System.out.println("Opcao incorreta.");
            }
        }
        scanner.close();
    }
}