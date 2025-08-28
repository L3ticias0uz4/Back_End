package sistema_de_transporte;

public class Veiculo {
		
private String modelo;
	
	
	
	private float Distancia;
	int velocidade;
	
	public Veiculo(String modelo, int velocidade) {
		this.modelo = modelo;
		this.velocidade = velocidade;
	}
	
	public String getModelo() {
		return modelo;
	}
	
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	
	public float getDistancia() {
		return Distancia;
	}
	
	public void setDistancia(float distancia) {
		Distancia = distancia;
	}
	
	public int getVelocidade() {
		return velocidade;
	}
	
	public void setVelocidade(int velocidade) {
		this.velocidade = velocidade;
	}
	public void tempo(float Distancia) {
		
		
		
		System.out.println(" vai demorar " + Distancia / velocidade + " Horas(s) para percorrer sua distancia");
	}
	}
		