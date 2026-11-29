package br.edu.unespar.hotel_api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.edu.unespar.hotel_api.model.*;
import br.edu.unespar.hotel_api.strategy.EstrategiaPreco;

@Service
public class QuartoService {

	private final List<Quarto> quartos = new ArrayList<>();
	private long proxId = 1;
	private final Map<String, EstrategiaPreco> estrategias;
	
	public QuartoService(Map<String, EstrategiaPreco> estrategias) {
		this.estrategias = estrategias;
		
		quartos.add(new Quarto(
				proxId++,
				101,
				180.0,
				Tipo.SIMPLES,
				Disponibilidade.DISPONIVEL));
		
		quartos.add(new Quarto(
				proxId++,
				102,
				250.0,
				Tipo.DUPLO,
				Disponibilidade.OCUPADO));
		
	}
	
	public List<Quarto> listar(){
		return quartos;
	}
	
	public Quarto buscarPorId(Long id) {
		return quartos.stream().filter(
				q-> q.getId().equals(id))
				.findFirst()
				.orElse(null);
	}
	
	public Quarto adicionar(Quarto quarto) {
		quarto.setId(proxId++);
		
		quartos.add(quarto);
		
		return quarto;
	}
	
	public Quarto atualizar(Long id, Quarto novosDados) {
		Quarto quarto = buscarPorId(id);
		
		if(quarto == null) {
			return null;
		}
		
		quarto.setNumero(novosDados.getNumero());
		quarto.setValorDiaria(novosDados.getValorDiaria());
		quarto.setTipo(novosDados.getTipo());
		
		return quarto;
	}
	
	public boolean remover(Long id) {
		return quartos.removeIf(
				q-> q.getId()
				.equals(id));
	}
	
	public List<Quarto> buscarPorTipo(Tipo tipo) {
		return quartos.stream()
				.filter(q-> q.getTipo() == tipo
				).toList();
	}
	
	public List<Quarto> buscarPorDisponibilidade(Disponibilidade d){
		return quartos.stream()
				.filter(q -> q.getDisponibilidade() == d)
				.toList();
	}
	
	public List<Quarto> consultar(Tipo tipo, Double valorMaximo, Disponibilidade disponibilidade){
		Predicate<Quarto> filtro = q -> true;
		
		if(tipo != null) {
			filtro = filtro.and(q -> q.getTipo() == tipo);
		}
		
		if(valorMaximo != null) {
			filtro = filtro.and(q -> q.getValorDiaria() <= valorMaximo);
		}
		
		if(disponibilidade != null) {
			filtro = filtro.and(q -> q.getDisponibilidade() == disponibilidade);
		}
		
		return quartos.stream().filter(filtro).toList();			
	}
	
	public double calcularPreco(Long id, int dias, TipoTarifa tipoTarifa) {
		Quarto quarto = quartos.stream().filter(q -> q.getId() == id)
				.findFirst().orElseThrow(
						() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Quarto não encontrado."));
		
		EstrategiaPreco estrategia = estrategias.get(tipoTarifa.name());
		
		return estrategia.calcular(dias, quarto.getValorDiaria());
	}
	
}
