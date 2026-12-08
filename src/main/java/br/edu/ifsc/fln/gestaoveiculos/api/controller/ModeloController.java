package br.edu.ifsc.fln.gestaoveiculos.api.controller;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Modelo;
import br.edu.ifsc.fln.gestaoveiculos.service.MarcaService;
import br.edu.ifsc.fln.gestaoveiculos.service.ModeloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modelos")
@RequiredArgsConstructor
@Tag(name = "Modelos", description = "cadastro e consulta de modelos")
public class ModeloController {

    private final ModeloService modeloService;
    private final MarcaService marcaService;

    @GetMapping
    @Operation(summary = "listar modelos", description = "Retorna os modelos cadastrados")
    public ResponseEntity<List<Modelo>> listarModelos(){
        return ResponseEntity.ok(modeloService.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca por id", description = "Retorna um modelo cadastrado pelo id")
    public ResponseEntity<Modelo> buscarModelo(@PathVariable Integer id){
        return ResponseEntity.ok(modeloService.buscar(id));
    }

    @PostMapping
    @Operation(summary = "Cria um novo modelo", description = "Cria um modelo e devolve o objeto no corpo da request")
    public ResponseEntity<Modelo> criarModelo(@RequestBody @Valid Modelo modelo){

        modelo.setMarca(marcaService.buscar(modelo.getMarca().getId()));

        modelo = modeloService.criar(modelo);

        return ResponseEntity.status(HttpStatus.CREATED).body(modelo);

    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um modelo existente", description = "Atualiza um modelo e devolve o objeto no corpo da request")
    public ResponseEntity<Modelo> atualizarModelo(@PathVariable Integer id, @RequestBody @Valid Modelo modelo){
        modelo.setId(id);
        /*modelo.setMarca(marcaService.buscar(modelo.getMarca().getId()));
        modelo = modeloService.atualizar(id, modelo);*/

        return ResponseEntity.ok(modeloService.atualizar(id, modelo));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui um modeloo existente", description = "Exclui definitivamente um modelo")
    public ResponseEntity<Void> deletarModelo(@PathVariable Integer id){

        modeloService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
