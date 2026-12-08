package br.edu.ifsc.fln.gestaoveiculos.api.controller;

import br.edu.ifsc.fln.gestaoveiculos.api.dto.VeiculoRequestDTO;
import br.edu.ifsc.fln.gestaoveiculos.api.dto.VeiculoResponseDTO;
import br.edu.ifsc.fln.gestaoveiculos.service.ClienteService;
import br.edu.ifsc.fln.gestaoveiculos.service.CorService;
import br.edu.ifsc.fln.gestaoveiculos.service.ModeloService;
import br.edu.ifsc.fln.gestaoveiculos.service.VeiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
@RequiredArgsConstructor
@Tag(name = "Veículos", description = "cadastro e consulta de veículos")
public class VeiculoController {

    private final VeiculoService veiculoService;
    private final ModeloService modeloService;
    private final ClienteService clienteService;
    private final CorService corService;

    @GetMapping
    @Operation(summary = "listar veículos", description = "Retorna os veículos cadastrados")
    public ResponseEntity<List<VeiculoResponseDTO>> listarVeiculos(){
        return ResponseEntity.ok(veiculoService.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca por id", description = "Retorna um veículo cadastrado pelo id")
    public ResponseEntity<VeiculoResponseDTO> buscarVeiculo(@PathVariable Integer id){
        return ResponseEntity.ok(veiculoService.buscar(id));
    }

   @PostMapping
   @Operation(summary = "Cria um novo veículoo", description = "Cria um veículo e devolve o objeto no corpo da request")
    public ResponseEntity<VeiculoResponseDTO> criarVeiculo(@RequestBody @Valid VeiculoRequestDTO veiculo){
        return ResponseEntity.status(HttpStatus.CREATED).body(veiculoService.criar(veiculo));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um veículo existente", description = "Atualiza um veículo e devolve o objeto no corpo da request")
    public ResponseEntity<VeiculoResponseDTO> atualizarVeiculo(@PathVariable Integer id, @RequestBody @Valid VeiculoRequestDTO veiculo){
        return ResponseEntity.ok(veiculoService.atualizar(id, veiculo));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui um veículo existente", description = "Exclui definitivamente um veículo")
    public ResponseEntity<Void> deletarVeiculo(@PathVariable Integer id){

        veiculoService.deletar(id);
        return ResponseEntity.noContent().build();

    }
}
