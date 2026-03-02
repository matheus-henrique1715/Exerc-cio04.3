package view;
import controller.Operacao;
import javax.swing.JOptionPane;
public class Principal {

	public static void main(String[] args) {
		Operacao operacao = new Operacao();
		String conversao;
		int n, tamanho;
		do
		{
			n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
		}
		while (n > 2000);
		conversao = operacao.binario(n);
		tamanho = conversao.length() - 1;
		System.out.println("" + n + " em binário é " + operacao.inverter(conversao, tamanho));
	}
}
