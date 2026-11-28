package br.edu.unespar.hotel.service;

import java.util.ArrayList;
import java.util.List;

import br.edu.unespar.hotel.model.Disponibilidade;
import org.springframework.stereotype.Service;

import java.util.function.Predicate;

import br.edu.unespar.hotel.model.Quarto;
import br.edu.unespar.hotel.model.Tipo;

import br.edu.unespar.hotel.model.TiposTarifa;
import br.edu.unespar.hotel.strategy.Preco;
import br.edu.unespar.hotel.strategy.PrecoNormal;
import br.edu.unespar.hotel.strategy.PrecoPromo;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class QuartoService {

    private final List<Quarto> quartos = new ArrayList<>();

    private long proximoId = 1;

    public QuartoService() {

        quartos.add(new Quarto(proximoId++,
                101,
                180.0,
                Tipo.SIMPLES));

        quartos.add(new Quarto(proximoId++,
                102,
                250.0,
                Tipo.DUPLO));
    }

    public List<Quarto> listar() {
        return quartos;
    }

    // att 32 buscar quarto por ID

    /*
    * uso esse metodo para percoorer os quartos da lista, filtro o id com F q -> q.getId).euqual id
    * obtenho o primeiro uqarto com findfirst()
    * o se nao encotramos orElse apra null
    * */

    public Quarto buscarPorId(Long id) {
        return quartos.stream()
                .filter(q -> q.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    //post
    public Quarto addQuarto(Quarto quarto) {
        quarto.setId(proximoId++);

        quartos.add(quarto);

        return quarto;
    }

    public Quarto AtualizarQuarto(Long id, Quarto NovoQuarto) {
        Quarto quarto = buscarPorId(id);

        if (quarto == null) {
            return null;
        }

        quarto.setNumero(NovoQuarto.getNumero());
        quarto.setValorDiaria(NovoQuarto.getValorDiaria());
        quarto.setTipo(NovoQuarto.getTipo());
        quarto.setDisponibilidade(NovoQuarto.getDisponibilidade());

        return quarto;
    }
    /*
    removendo os quartos que atendem a requisição necesaria ara exclusao
     */
    public boolean DeleteQuarto(Long id) {
        return quartos.removeIf(q -> q.getId().equals(id));
    }

    public List<Quarto> buscaPortipo(Tipo tipo) {
        return quartos.stream().filter(q -> q.getTipo() == tipo).toList();
    }


    // desafios 01

    public List<Quarto> buscarDisponiveis() {

        return quartos.stream()
                .filter(q -> q.getDisponibilidade() == Disponibilidade.DISPONIVEL)
                .toList();
    }


    // desafio 2 com predicate

    public List<Quarto> Consulta(Tipo tipo, Double valorDiariamax,
                                 Disponibilidade disponibilidade) {

        // Inicialmente, todos os quartos são aceitos
        Predicate<Quarto> filtro = q -> true;

        if (tipo != null) {
            filtro = filtro.and(q -> q.getTipo() == tipo);
        }

        if (valorDiariamax != null) {
            filtro = filtro.and(q -> q.getValorDiaria() <= valorDiariamax);
        }

        if (disponibilidade != null) {
            filtro = filtro.and(q -> q.getDisponibilidade() == disponibilidade);
        }

        return quartos.stream().filter(filtro).toList();
    }

    //Desafio 60 ?

    public double calcPrecoDiaria(Long id, int dias, TiposTarifa tiposTarifa) {

        Quarto quarto = buscarPorId(id);

        if (quarto == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Quarto nao encontrado");
        }

        if (dias <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Quantidade de dias invalida");
        }

        Preco preco;

        if (tiposTarifa == TiposTarifa.PROMOCIONAL) {

            preco = new PrecoPromo();

        } else {

            preco = new PrecoNormal();
        }

        return preco.calcular(quarto, dias);
    }
}
