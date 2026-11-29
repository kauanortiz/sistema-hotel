package br.edu.unespar.hotel_api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.edu.unespar.hotel_api.model.Disponibilidade;
import br.edu.unespar.hotel_api.model.Quarto;
import br.edu.unespar.hotel_api.model.Tipo;
import br.edu.unespar.hotel_api.model.TipoTarifa;
import br.edu.unespar.hotel_api.service.QuartoService;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

	private final QuartoService service;
	
	public QuartoController(QuartoService service) {
		this.service = service;
	}
	
	@GetMapping
	public List<Quarto> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public Quarto buscar(@PathVariable Long id) {
		return service.buscarPorId(id);
	}
	
	@PostMapping
	public Quarto adicionar(@RequestBody Quarto quarto) {
		return service.adicionar(quarto);
	}
	
	@PutMapping("/{id}")
	public Quarto atualizar(@PathVariable Long id, @RequestBody Quarto quarto) {
		return service.atualizar(id, quarto);
	}
	
	@DeleteMapping("/{id}")
	public void remover(@PathVariable Long id) {
		service.remover(id);
	}
	
	@GetMapping("/tipo")
	public List<Quarto> buscarPorTipo(@RequestParam Tipo tipo){
		return service.buscarPorTipo(tipo);
	}
	
	@GetMapping("/disponibilidade/{disponibilidade}")
	public List<Quarto> buscarPorDisponibilidade(@PathVariable Disponibilidade disponibilidade){
		return service.buscarPorDisponibilidade(disponibilidade);
	}
	
	@GetMapping("/consulta")
	public List<Quarto> consultar(
			@RequestParam(required = false) Tipo tipo,
			@RequestParam(required = false) Double valorMaximo,
			@RequestParam(required = false) Disponibilidade disponibilidade){
		return service.consultar(tipo, valorMaximo, disponibilidade);
	}
	
	@GetMapping("/{id}/preco")
	public ResponseEntity<Double> calcularPreco(
			@PathVariable Long id,
			@RequestParam int dias,
			@RequestParam(defaultValue = "NORMAL") TipoTarifa tipoTarifa){
		double valorTotal = service.calcularPreco(id, dias, tipoTarifa);
		
		return ResponseEntity.ok(valorTotal);
	}
}
