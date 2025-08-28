package cache_de_pessoas;
		 
	import java.util.ArrayList;
	import java.util.LinkedList;
	import java.util.List;
	import java.util.Scanner;

	public class Main {
	public static void main(String[] args) {
		
	        List<Pessoa> banco = new ArrayList<>();
	        LinkedList<Pessoa> cache = new LinkedList<>();

	        banco.add(new Pessoa(1, "Adriely", 25));
	        banco.add(new Pessoa(2, "Vitor", 30));
	        banco.add(new Pessoa(3, "Ramon", 22));
	        banco.add(new Pessoa(4, "Grazi", 45));
	        banco.add(new Pessoa(5, "Pucas", 33));

	        Scanner sc = new Scanner(System.in);
	        int idProcurado;

	        while (true) {
	            System.out.print("Digite o ID da pessoa (ou 0 para sair): ");
	            idProcurado = sc.nextInt();

	            if (idProcurado == 0) {
	                break;
	            }

	            Pessoa pessoaEncontrada = null;
	            for (Pessoa p : cache) {
	                if (p.getId() == idProcurado) {
	                    pessoaEncontrada = p;
	                    break;
	                }
	            }

	            if (pessoaEncontrada != null) {
	                System.out.println("Pessoa encontrada no cache: " + pessoaEncontrada);
	            } else {
	                
	                for (Pessoa p : banco) {
	                    if (p.getId() == idProcurado) {
	                        pessoaEncontrada = p;
	                        break;
	                    }
	                }

	                if (pessoaEncontrada != null) {
	                  
	                    if (cache.size() >= 10) {
	                        cache.removeFirst();
	                    }
	                    cache.addLast(pessoaEncontrada);
	                    System.out.println("Pessoa buscada no banco e adicionada ao cache: " + pessoaEncontrada);
	                } else {
	                    System.out.println("Pessoa com ID " + idProcurado + " não encontrada.");
	                }
	            }
	        }
	        sc.close();
	}
	}
	     