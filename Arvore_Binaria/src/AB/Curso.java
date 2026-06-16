package AB;

public class Curso {
	private int codigo;
	private String nome;
	private int cargaH;
	private String area;
	
	private Curso esquerdo;
	private Curso direito;
	
	public Curso(int codigo, String nome, int cargaH, String area) {
		this.codigo = codigo;
		this.nome = nome;
		this.cargaH = cargaH;
		this.area = area;
		this.esquerdo = null;
		this.direito = null;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getCargaH() {
		return cargaH;
	}

	public void setCargaH(int cargaH) {
		this.cargaH = cargaH;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public Curso getEsquerdo() {
		return esquerdo;
	}

	public void setEsquerdo(Curso esquerdo) {
		this.esquerdo = esquerdo;
	}

	public Curso getDireito() {
		return direito;
	}

	public void setDireito(Curso direito) {
		this.direito = direito;
	}
}
