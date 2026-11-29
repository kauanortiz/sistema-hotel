package br.edu.unespar.hotel_api.strategy;

import org.springframework.stereotype.Component;

import br.edu.unespar.hotel_api.model.TipoTarifa;

@Component("NORMAL")
public class PrecoNormal implements EstrategiaPreco{

	@Override
	public double calcular(int dias, double valorDiaria) {
		return dias * valorDiaria;
	}



}
