package CSVParserFileReader;

public class Paquete {
	
	private int id;
	private String codigo;
	private double pesoKg;
	private boolean contieneAlimentos; // 1 = true, 0 = false
    private int nivelUrgencia; // 1..100
	    
	public Paquete(int id, String codigo, double pesoKg, boolean contieneAlimentos, int nivelUrgencia) {
		super();
		this.id = id;
		this.codigo = codigo;
		this.pesoKg = pesoKg;
		this.contieneAlimentos = contieneAlimentos;
		this.nivelUrgencia = nivelUrgencia;
	}
				
	public int getId() {
		return id;
	}
		
	public String getCodigo() {
		return codigo;
	}
		
	public double getPesoKg() {
		return pesoKg;
	}
		
	public boolean contieneAlimentos() {
		return contieneAlimentos;
	}
		
	public int getNivelUrgencia() {
		return nivelUrgencia;
	}
	public String toString() {
		return id+" "+codigo+" "+pesoKg+" "+contieneAlimentos+" "+nivelUrgencia;
	}
}
