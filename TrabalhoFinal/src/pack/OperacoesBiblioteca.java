package pack;

public interface OperacoesBiblioteca {
	void adicionarItem(ItemBiblioteca item);
	//void buscar?? não sei o quanto fácil é fazer
	void emprestimoItem (ItemEmprestimo emprestimo);
	void devolucaoItem (ItemEmprestimo emprestimo);
}
