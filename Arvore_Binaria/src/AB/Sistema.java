package AB;

public class Sistema{
	public Curso raiz = null;
	
	public void inserir(Curso novo, Curso atual) {
		if(this.raiz == null) {
			this.raiz = novo;
		}else{
			if(novo.getCodigo() < atual.getCodigo()) {
				if(atual.getEsquerdo() == null) {
					atual.setEsquerdo(novo);
				}else {
					inserir(novo, atual.getEsquerdo());
				}
			}else {
				if(atual.getDireito() == null) {
					atual.setDireito(novo);
				}else {
					inserir(novo, atual.getDireito());
				}
			}
		}
	}
	
	public Curso buscar(int codigo) {
		if(codigo == raiz.getCodigo()) {
			return raiz;
		}
		
		Curso atual = this.raiz;
		
		while(atual != null && atual.getCodigo() != codigo) {
			if(atual.getCodigo() != codigo && atual.getEsquerdo() == null && atual.getDireito() == null) {
				return raiz;
			}
			
			if(codigo < atual.getCodigo()) {
				atual = atual.getEsquerdo();
			}else {
				atual = atual.getDireito();
			}
		}
		return atual;
	}
	
	public void buscarRemover(Curso remocao, Curso paiRemocao) {
		
		if(remocao != raiz) {
			if(remocao.getCodigo() < paiRemocao.getCodigo()) {
				if(paiRemocao.getEsquerdo() == remocao) {
					remover(remocao, paiRemocao);
				}else {
					buscarRemover(remocao, paiRemocao.getEsquerdo());
				}
			}else {
				if(paiRemocao.getDireito() == remocao) {
					remover(remocao, paiRemocao);
				}else {
					buscarRemover(remocao, paiRemocao.getDireito());
				}
			}
		}else {
			removerRaiz();
		}
		
	}
	
	public void remover(Curso remocao, Curso pai) {
		boolean esq = false;
		if(pai.getEsquerdo() == remocao) {esq = true;}
		
		if(remocao.getEsquerdo()==null && remocao.getDireito()==null) {
			if(esq) {
				pai.setEsquerdo(null);
			} else {
				pai.setDireito(null);
			}
		}else {
			if(remocao.getEsquerdo()!=null && remocao.getDireito()!=null) {
				Curso substitutoPai = remocao;
			    Curso substituto = remocao.getEsquerdo();
			   
			    while(substituto.getDireito() != null) {
			        substitutoPai = substituto;
			        substituto = substituto.getDireito();
			    }
			    
			    if (substitutoPai != remocao) {
			        substitutoPai.setDireito(substituto.getEsquerdo());
			    } else {
			        substitutoPai.setEsquerdo(substituto.getEsquerdo());
			    }
			    
			    substituto.setDireito(remocao.getDireito());
			    if (remocao.getEsquerdo() != substituto) {
			        substituto.setEsquerdo(remocao.getEsquerdo());
			    }
			    
			    if(esq) {
			        pai.setEsquerdo(substituto);
			    }else {
			        pai.setDireito(substituto);
			    }
			}else {
				if(remocao.getEsquerdo() == null) {
					if(esq) {
						pai.setEsquerdo(remocao.getDireito());
					}else {
						pai.setDireito(remocao.getDireito());
					}
				} else {
					if(esq) {
						pai.setEsquerdo(remocao.getEsquerdo());
					}else {
						pai.setDireito(remocao.getEsquerdo());
					}
				}
			}
		}
	}
	
	private void removerRaiz() {
	    if (raiz.getEsquerdo() == null && raiz.getDireito() == null) {
	        raiz = null;
	    }else if (raiz.getEsquerdo() != null && raiz.getDireito() != null) {
	        Curso substitutoPai = raiz;
	        Curso substituto = raiz.getEsquerdo();
	        
	        while (substituto.getDireito() != null) {
	            substitutoPai = substituto;
	            substituto = substituto.getDireito();
	        }
	        
	        if (substitutoPai != raiz) {
	            substitutoPai.setDireito(substituto.getEsquerdo());
	        } else {
	            substitutoPai.setEsquerdo(substituto.getEsquerdo());
	        }
	        substituto.setDireito(raiz.getDireito());
	        if (raiz.getEsquerdo() != substituto) {
	            substituto.setEsquerdo(raiz.getEsquerdo());
	        }
	        raiz = substituto;
	    } 
	    else {
	        if (raiz.getEsquerdo() == null) {
	            raiz = raiz.getDireito();
	        } else {
	            raiz = raiz.getEsquerdo();
	        }
	    }
	}
	
	public void emOrdem(Curso atual) {
		if(atual!=null){
		emOrdem(atual.getEsquerdo());
		System.out.println("[Cód: " + atual.getCodigo() + " | " + atual.getNome() + " | " + atual.getCargaH() + "hrs | Área: " + atual.getArea() + "]");
		emOrdem(atual.getDireito());
		}
	}
	
	public void preOrdem(Curso atual) {
		if(atual!=null) {
		System.out.println("[Cód: " + atual.getCodigo() + " | " + atual.getNome() + " | " + atual.getCargaH() + "hrs | Área: " + atual.getArea() + "]");
		preOrdem(atual.getEsquerdo());
		preOrdem(atual.getDireito());
		}
	}
	
	public void posOrdem(Curso atual) {
		if(atual!=null){
		posOrdem(atual.getEsquerdo());
		posOrdem(atual.getDireito());
		System.out.println("[Cód: " + atual.getCodigo() + " | " + atual.getNome() + " | " + atual.getCargaH() + "hrs | Área: " + atual.getArea() + "]");
		}
	}
	
	public int quantidade(Curso atual) {
	    if (atual == null) {
	        return 0;
	    }
	    return 1 + quantidade(atual.getEsquerdo()) + quantidade(atual.getDireito());
	}
	
	public int altura(Curso atual) {
	    if (atual == raiz) {
	        return 0;
	    }
	    int alturaEsq = altura(atual.getEsquerdo());
	    int alturaDir = altura(atual.getDireito());
	    
	    if (alturaEsq > alturaDir) {
	        return 1 + alturaEsq;
	    } else {
	        return 1 + alturaDir;
	    }
	}
	
	public Curso maiorCurso(Curso atual) {
	    if (atual.getDireito() == null) {
	        return atual;
	    } else {
	    	return maiorCurso(atual.getDireito());
	    }
	}
	
	public Curso menorCurso(Curso atual) {
	    if (atual.getEsquerdo() == null) {
	        return atual;
	    } else {
	    	return menorCurso(atual.getEsquerdo());
	    }
	}
}
