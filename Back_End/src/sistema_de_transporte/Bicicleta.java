package sistema_de_transporte;

public class Bicicleta extends Veiculo{
	
	public Bicicleta(String modelo, int velocidade) {
		super(modelo, velocidade);
	}
	public void tempo(float Distancia) {
		System.out.printf("De bicicleta");
		super.tempo(Distancia);
		
	}

}