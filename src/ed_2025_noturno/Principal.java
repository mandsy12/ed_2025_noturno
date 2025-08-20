package ed_2025_noturno;

public class Principal {

	public static void main(String[] args) {
		
		Revista r1  = new Revista();
		r1.setNome ("Quatro Rodas");
		
		Revista r2 = new Revista();
		r2.setNome ("Turma da Mônica");
		
		System.out.println(r1.getNome());
		System.out.println(r2.getNome());
		
		Revista r3 = new Revista();
		r3.setAssunto ("Meio Automobilístico");
		
		Revista r4 = new Revista();
		r4.setAssunto ("Infantil");
		
		System.out.println(r3.getAssunto());
		System.out.println(r4.getAssunto());
		
		
		Revista r5 = new Revista();
		r5.setPaginas(15);
		
		System.out.println(r5.getPaginas());
		
		
	}	
	
}
