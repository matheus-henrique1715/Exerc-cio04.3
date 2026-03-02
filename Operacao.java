package controller;

public class Operacao {
	public Operacao()
	{
		super();
	}
	public String binario(int n)
	{
		String res;
		if (n > 0)
		{
			res = String.valueOf(n % 2);
			return res + binario(n / 2); //chamada de passo
		}
		else //condicao de parada
		{
			return "";
		}
	}
	public String inverter(String palavra, int tamanho)
	{
		String res;
		if (tamanho < 0)
		{
			return "";
		}
		else
		{
			res = palavra.substring(tamanho, tamanho + 1);
			return res + inverter(palavra, tamanho - 1);
		}
	}
}
