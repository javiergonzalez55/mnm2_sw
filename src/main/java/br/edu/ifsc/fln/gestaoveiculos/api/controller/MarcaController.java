package br.edu.ifsc.fln.gestaoveiculos.api.controller;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Marca;
import br.edu.ifsc.fln.gestaoveiculos.service.MarcaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marcas")
@RequiredArgsConstructor
@Tag(name = "Marcas", description = "cadastro e consulta de marcas")
public class MarcaController {

    private final MarcaService service;

    @GetMapping
    @Operation(summary = "listar marcas", description = "Retorna as marcas cadastradas")
    public ResponseEntity<List<Marca>> listarMarcas(){
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca por id", description = "Retorna uma marca cadastrada pelo id")
    public ResponseEntity<Marca> buscarMarca(@PathVariable Integer id){
        return ResponseEntity.ok(service.buscar(id));
    }

    @PostMapping
    @Operation(summary = "Cria uma nova marca", description = "Cria uma marca e devolve o objeto no corpo da request")
    public ResponseEntity<Marca> criarMarca(@RequestBody @Valid Marca marca){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(marca));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma marca existente", description = "Atualiza uma marca e devolve o objeto no corpo da request")
    public ResponseEntity<Marca> atualizarMarca(@PathVariable Integer id, @RequestBody @ Valid Marca marca){
        //marca.setId(id);

        return ResponseEntity.ok(service.atualizar(id, marca));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui uma marca existente", description = "Exclui definitivamente uma marca")
    public ResponseEntity<Void> deletarMarca(@PathVariable Integer id){

        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
