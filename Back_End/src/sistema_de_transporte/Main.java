package sistema_de_transporte;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Veiculo vei = new Veiculo("",0);
		Scanner sc = new Scanner(System.in);
		Carro car = new Carro("Renault kwid",80);
		Bicicleta bike = new Bicicleta("Caloi",20);
		Onibus bus = new Onibus("Mercedes",60,0);
		
		
			System.out.println("Qual a distancia você ira percorrer ");
			vei.setDistancia(sc.nextFloat());
			System.out.println("Quantas paradas vão ter");
			bus.setParada(sc.nextInt());
			car.tempo(vei.getDistancia());
			bike.tempo(vei.getDistancia());
			bus.tempo(vei.getDistancia());
			sc.close();
		} 
	}