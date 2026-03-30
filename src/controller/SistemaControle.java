package controller;

import model.*;
import java.util.*;
import java.time.LocalDateTime;

public class SistemaControle {

	List<Atendimento> atendimentos = new ArrayList<>();
	int idAtendimento = 1;
	
    Scanner entrada = new Scanner(System.in);

    List<Tutor> tutores = new ArrayList<>();
    List<Animal> animais = new ArrayList<>();

    int idTutor = 1;
    int idAnimal = 1;

    public void iniciar() {
        while (true) {
            System.out.println("1 - Cadastrar Tutor");
            System.out.println("2 - Login");
            int op = entrada.nextInt();

            if (op == 1) cadastrarTutor();
            else if (op == 2) login();
        }
    }

    private void cadastrarTutor() {
        System.out.print("Nome: ");
        String nome = entrada.next();
        System.out.print("Email: ");
        String email = entrada.next();
        System.out.print("Senha: ");
        String senha = entrada.next();

        tutores.add(new Tutor(idTutor++, nome, email, senha));
        System.out.println("Cadastrado!");
    }

    private void login() {
        System.out.print("Email: ");
        String email = entrada.next();

        System.out.print("Senha: ");
        String senha = entrada.next();

        for (Tutor t : tutores) {
            if (t.getEmail().equals(email) && t.getSenha().equals(senha)) {
                System.out.println("Login realizado!");
                menuTutor(t);
                return;
            }
        }

        System.out.println("Email ou senha incorretos!");
    }

    private void menuTutor(Tutor t) {
        while (true) {
        	System.out.println("1 - Cadastrar Animal");
        	System.out.println("2 - Listar");
        	System.out.println("3 - Atualizar");
        	System.out.println("4 - Remover");
        	System.out.println("5 - Agendar Atendimento");
        	System.out.println("6 - Ver Histórico");

            int op = entrada.nextInt();

            if (op == 1) cadastrarAnimal(t);
            if (op == 2) listarAnimais(t);
            if (op == 3) atualizarAnimal(t);
            if (op == 4) removerAnimal(t);
            if (op == 5) agendarAtendimento(t);
            if (op == 6) verHistorico(t);
        }
    }

	private void verHistorico(Tutor t) {
	    for (Atendimento at : atendimentos) {
	        if (at.getAnimal().getTutor().getId() == t.getId()) {
	        	System.out.println(
	        		    "\nAnimal: " + at.getAnimal().getNome() +
	        		    "\nEspécie: " + at.getAnimal().getEspecie() +
	        		    "\nData: " + at.getData()
	        		);
	        }
	    }
	}
	
	private void cadastrarAnimal(Tutor t) {
        System.out.print("Nome: ");
        String nome = entrada.next();
        System.out.print("Espécie: ");
        String especie = entrada.next();
        System.out.print("Idade: ");
        int idade = entrada.nextInt();

        animais.add(new Animal(idAnimal++, nome, especie, idade, t));
    }

    private void listarAnimais(Tutor t) {
        for (Animal a : animais) {
            if (a.getTutor().getId() == t.getId()) {
                System.out.println("\nID:" + a.getId() + "\nNome:" + a.getNome()+ "\nEspecie:" + a.getEspecie() + "\nIdade:" + a.getIdade());
            }
        }
    }

    private Animal escolherAnimal(Tutor t) {
    	listarAnimais(t);

    	if (animais.isEmpty()) {
    	    System.out.println("Nenhum animal cadastrado!");
    	    return null;
    	}
        System.out.print("ID: ");
        int id = entrada.nextInt();

        for (Animal a : animais) {
            if (a.getId() == id) return a;
        }
        return null;
    }

    
    private void agendarAtendimento(Tutor t) {
        Animal a = escolherAnimal(t);
        if (a == null) return;

        for (Atendimento at : atendimentos) {
            if (at.getAnimal().getId() == a.getId()) {
                long horas = java.time.Duration.between(at.getData(), LocalDateTime.now()).toHours();

                if (horas < 24) {
                    System.out.println("Já teve atendimento nas últimas 24h!");
                    return;
                }
            }
        }

        atendimentos.add(new Atendimento(idAtendimento++, a, LocalDateTime.now()));
        System.out.println("Agendado!");
    }
    
    private void atualizarAnimal(Tutor t) {
        Animal a = escolherAnimal(t);
        if (a != null) {
            System.out.print("Novo nome: ");
            a.setNome(entrada.next());
        }
    }

    private void removerAnimal(Tutor t) {
        Animal a = escolherAnimal(t);
        if (a != null) {
            animais.remove(a);
            System.out.println("Removido!");
        }
    }
}
