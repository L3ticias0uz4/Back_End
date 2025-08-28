package sistema_de_transporte;

public class Carro extends Veiculo{
	
	public Carro(String modelo, int velocidade) {
		super(modelo, velocidade);
	}

	@Override
	public void tempo(float Distancia) {
		System.out.print("De carro");
		super.tempo(Distancia);
		
	}
	
	
}