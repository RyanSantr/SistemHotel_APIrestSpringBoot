package br.edu.unespar.hotel.controller;

import java.util.List;

import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;
import br.edu.unespar.hotel.service.QuartoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import br.edu.unespar.hotel.model.Disponibilidade;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.http.ResponseEntity;

import br.edu.unespar.hotel.model.TiposTarifa;


@RestController
@RequestMapping("/quartos")


public class QuartoController {

    public final QuartoService service;

    // injeção de dependencia // nao precis fazer QuartoService = new Quartoservice dentro do código :)) só felicidade

    public QuartoController(QuartoService service){
        this.service = service;
    }

    // lista todos
    @GetMapping
    public List<Quarto> obterQuarto()
    {
        return service.listar();
    }

    //busca por id
    @GetMapping("/{id}")
    public ResponseEntity<Quarto> obterQuarto(@PathVariable Long id) {

        Quarto quarto = service.buscarPorId(id);

        if (quarto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(quarto);
    }

    // att 35 feita usando o POST para add o quarto
    @PostMapping
    public ResponseEntity<Quarto> adicionarQuarto(@RequestBody Quarto quarto) {

        Quarto novoQuarto = service.addQuarto(quarto);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoQuarto);  // Só para para retornar e verificar qeu foi criado o htttp/ mesmo
    }

    // modifcando os quartos

    @PutMapping("/{id}")
    public ResponseEntity<Quarto> atualizarQuarto(
            @PathVariable Long id,
            @RequestBody Quarto quarto) {

        Quarto quartoAtualizado = service.AtualizarQuarto(id, quarto);

        if (quartoAtualizado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(quartoAtualizado);
    }

    //deletando quarto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removerQuarto(@PathVariable Long id) {

        if (service.DeleteQuarto(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // busca por tipo
    @GetMapping("/tipo")
    public List<Quarto> obterQuartoPorTipo(@RequestParam Tipo tipo) {
        return service.buscaPortipo(tipo);
    }

    // busca por disponibvilidade
    @GetMapping("/disponiveis")
    public List<Quarto> buscarDisponiveis() {
        return service.buscarDisponiveis();
    }

    // consulta geral
    @GetMapping("/consulta")
    public List<Quarto> Consultar(
            @RequestParam(required = false) Tipo tipo,
            @RequestParam(required = false) Double valorMaximo,
            @RequestParam(required = false) Disponibilidade disponibilidade) {

        return service.Consulta(tipo, valorMaximo, disponibilidade);
    }

    // calc preço de diarias
    @GetMapping("/{id}/preco")
    public double calcPrecoDiaria(
            @PathVariable Long id,
            @RequestParam int dias,
            @RequestParam TiposTarifa tipoTarifa) {

        return service.calcPrecoDiaria(id, dias, tipoTarifa);
    }
}

