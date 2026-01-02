package lista;

public class Produto {
	
	String nome;
	int quantidade;
	double precoUnitario;
	
	public Produto(String nome, int quantidade, double precoUnitario) {
		this.nome = nome;
		this.quantidade = quantidade;
		this.precoUnitario = precoUnitario;
		
	}
	 public double getTotal() {
		 return quantidade * precoUnitario;
		 
		 
	 }
}
