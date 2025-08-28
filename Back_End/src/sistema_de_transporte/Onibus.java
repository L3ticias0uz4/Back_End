package sistema_de_transporte;

public class Onibus extends Veiculo {
	private int parada;
	private float tempo;
	public Onibus(String modelo, int velocidade, int parada) {
		super(modelo, velocidade);
		this.parada = parada;
	}
	
	@Override
	public void tempo(float Distancia) {
		
		Distancia = (Distancia / velocidade);
		
		tempo = parada * 15;
		
		tempo = Distancia *60 + (tempo) ;
		tempo = tempo /60;
		
		System.out.printf( "De onibus vai demorar "+tempo+"h");
	}

	public int getParada() {
		return parada;
	}

	public void setParada(int parada) {
		this.parada = parada;
	}
	
	
	
}