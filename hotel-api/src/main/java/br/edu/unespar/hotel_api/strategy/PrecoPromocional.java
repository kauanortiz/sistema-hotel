package br.edu.unespar.hotel_api.strategy;

import org.springframework.stereotype.Component;

@Component("PROMOCIONAL")
public class PrecoPromocional implements EstrategiaPreco{

	@Override
	public double calcular(int dias, double valorDiaria) {
		return (dias * valorDiaria) * 0.80;
	}
	
}
