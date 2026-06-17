package AB;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		int res = 11;
		Scanner sc = new Scanner(System.in);
		Sistema app = new Sistema();
		
		while(res != 0) {
			switch (res) {
			case 1:
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  INSERIR NOVO CURSO   ");
				System.out.println("=========================================");
				System.out.println("DIGITE AS INFORMAÇÕES REFERENTES AO CURSO");
				System.out.println("OU 11 PARA VOLTAR REINICIANDO:");
				System.out.println("=========================================");
				System.out.print("Codigo: ");
				int cod = sc.nextInt();
				sc.nextLine();
				if(cod == 11) { res = 11; break; }
				
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  INSERIR NOVO CURSO   ");
				System.out.println("=========================================");
				System.out.println("DIGITE AS INFORMAÇÕES REFERENTES AO CURSO");
				System.out.println("CODIGO: " + cod);
				System.out.println("=========================================");
				System.out.print("Nome: ");
				String nome = sc.nextLine();
				if(nome.equals("11")) { res = 11; break; }
				
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  INSERIR NOVO CURSO   ");
				System.out.println("=========================================");
				System.out.println("DIGITE AS INFORMAÇÕES REFERENTES AO CURSO");
				System.out.println("CODIGO: " + cod);
				System.out.println("NOME: " + nome);
				System.out.println("=========================================");
				System.out.print("Carga Horaria: ");
				int ch = sc.nextInt();
				sc.nextLine();
				if(ch == 11) { res = 11; break; }
				
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  INSERIR NOVO CURSO   ");
				System.out.println("=========================================");
				System.out.println("DIGITE AS INFORMAÇÕES REFERENTES AO CURSO");
				System.out.println("CODIGO: " + cod);
				System.out.println("NOME: " + nome);
				System.out.println("CARGA HORARIA: " + ch);
				System.out.println("=========================================");
				System.out.print("Area: ");
				String area = sc.nextLine();
				if(area.equals("11")) { res = 11; break; }
				
				Curso cursoN = new Curso(cod, nome, ch, area);
				app.inserir(cursoN, app.raiz);
				
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  NOVO CURSO INSERIDO!!  ");
				System.out.println("=========================================");
				System.out.println("CODIGO: " + cod);
				System.out.println("NOME: " + nome);
				System.out.println("CARGA HORARIA: " + ch);
				System.out.println("AREA: " + area);
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;
			
			case 2:
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  BUSCAR CURSO   ");
				System.out.println("=========================================");
				System.out.println("DIGITE O CODIGO DO CURSO");
				System.out.println("=========================================");
				System.out.print("Codigo: ");
				int codigo = sc.nextInt();
				
				Curso curso = app.buscar(codigo);
				
				if((curso == app.raiz && codigo != app.raiz.getCodigo())) {
					System.out.print("\n".repeat(40));
					System.out.println("\n=========================================");
					System.out.println("  CURSO NÃO ENCONTRADO!!  ");
					System.out.println("=========================================");
					System.out.println("DIGITE 2 PARA TENTAR NOVAMENTE");
					System.out.println("OU 11 PARA VOLTAR AO MENU:");
					System.out.println("=========================================");
					System.out.print("Resposta: ");
					res = sc.nextInt();
					break;
				}
				
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  CURSO ENCONTRADO!!  ");
				System.out.println("=========================================");
				System.out.println("CODIGO: " + curso.getCodigo());
				System.out.println("NOME: " + curso.getNome());
				System.out.println("CARGA HORARIA: " + curso.getCargaH());
				System.out.println("AREA: " + curso.getArea());
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;

			case 3:
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  REMOVER CURSO   ");
				System.out.println("=========================================");
				System.out.println("DIGITE O CODIGO DO CURSO PARA REMOVER");
				System.out.println("=========================================");
				System.out.print("Codigo: ");
				codigo = sc.nextInt();
				
				curso = app.buscar(codigo);
				
				if(curso == null) {
					System.out.print("\n".repeat(40));
					System.out.println("\n=========================================");
					System.out.println("  CURSO NÃO ENCONTRADO!!  ");
					System.out.println("=========================================");
					System.out.println("DIGITE 3 PARA TENTAR NOVAMENTE");
					System.out.println("OU 11 PARA VOLTAR AO MENU:");
					System.out.println("=========================================");
					System.out.print("Resposta: ");
					res = sc.nextInt();
					break;
				}
				
				app.buscarRemover(curso, app.raiz);
				
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  CURSO "+curso.getCodigo()+" REMOVIDO!!");
				System.out.println("=========================================");
				System.out.println("NOME: " + curso.getNome());
				System.out.println("CARGA HORARIA: " + curso.getCargaH());
				System.out.println("AREA: " + curso.getArea());
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;

			case 4:
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  CURSOS EM ORDEM");
				System.out.println("=========================================");
				app.emOrdem(app.raiz);
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;

			case 5:
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  CURSOS EM PRÉ-ORDEM");
				System.out.println("=========================================");
				app.preOrdem(app.raiz);
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;

			case 6:
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("  CURSOS EM PÓS-ORDEM");
				System.out.println("=========================================");
				app.posOrdem(app.raiz);
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;

			case 7:
				System.out.print("\n".repeat(40));
				int qtd = app.quantidade(app.raiz);
				System.out.println("\n=========================================");
				System.out.println("  QUANTIDADE TOTAL DE CURSOS: "+qtd);
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;

			case 8:
				System.out.print("\n".repeat(40));
				int alt = app.altura(app.raiz);
				System.out.println("\n=========================================");
				System.out.println("  ALTURA DA ÁRVORE BINÁRIA: "+alt);
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;

			case 9:
				System.out.print("\n".repeat(40));
				curso = app.maiorCurso(app.raiz);
				System.out.println("\n=========================================");
				System.out.println("  CURSO COM MAIOR CÓDIGO   ");
				System.out.println("=========================================");
					System.out.println("CODIGO: " + curso.getCodigo());
					System.out.println("NOME: " + curso.getNome());
					System.out.println("CARGA HORARIA: " + curso.getCargaH());
					System.out.println("AREA: " + curso.getArea());
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;

			case 10:
				System.out.print("\n".repeat(40));
				curso = app.menorCurso(app.raiz);
				System.out.println("\n=========================================");
				System.out.println("  CURSO COM MENOR CÓDIGO   ");
				System.out.println("=========================================");
				System.out.println("CODIGO: " + curso.getCodigo());
				System.out.println("NOME: " + curso.getNome());
				System.out.println("CARGA HORARIA: " + curso.getCargaH());
				System.out.println("AREA: " + curso.getArea());
				System.out.println("=========================================");
				System.out.print("Digite 11 para continuar: ");
				res = sc.nextInt();
				break;

			default:
				System.out.print("\n".repeat(40));
				System.out.println("\n=========================================");
				System.out.println("   SISTEMA DE ORGANIZAÇÃO DE CURSOS   ");
				System.out.println("=========================================");
				System.out.println("1. Inserir curso");
				System.out.println("2. Buscar curso");
				System.out.println("3. Remover curso");
				System.out.println("4. Exibir cursos em ordem");
				System.out.println("5. Exibir cursos em pré-ordem");
				System.out.println("6. Exibir cursos em pós-ordem");
				System.out.println("7. Mostrar quantidade de cursos");
				System.out.println("8. Mostrar altura da árvore");
				System.out.println("9. Mostrar curso de maior código");
				System.out.println("10. Mostrar curso de menor código");
				System.out.println("0. Encerrar sistema");
				System.out.println("=========================================");
				System.out.println("Digite o número correspondente a opção que deseja!!");
				System.out.print("Resposta: ");
				res = sc.nextInt();
				
				if (res < 0 || res > 10) {
					res = 11;
				}
				break;
			}
		}
		System.out.println("\nSistema finalizado com sucesso!");
		sc.close();
	}
}