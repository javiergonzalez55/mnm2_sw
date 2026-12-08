package br.edu.ifsc.fln.gestaoveiculos.api.controller;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Cliente;
import br.edu.ifsc.fln.gestaoveiculos.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "cadastro e consulta de proprietários")
public class ClienteController {

    private final ClienteService service;

    @GetMapping
    @Operation(summary = "listar proprietários", description = "Retorna os proprietários cadastrados")
    public ResponseEntity<List<Cliente>> listarClientes(){
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca por id", description = "Retorna um proprietário cadastrado pelo id")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Integer id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("nome/{nome}")
    @Operation(summary = "Busca por nome", description = "Retorna um proprietário cadastrado pelo nome")
    public ResponseEntity<Cliente> buscarClientePorNome(@PathVariable String nome){

        return ResponseEntity.ok(service.buscarPorNome(nome));
    }

    @PostMapping
    @Operation(summary = "Cria um novo proprietário", description = "Cria um proprietário e devolve o objeto no corpo da request")
    public ResponseEntity<Cliente> criarCliente(@RequestBody @Valid Cliente cliente){

        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(cliente));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um proprietário existente", description = "Atualiza um proprietário e devolve o objeto no corpo da request")
    public ResponseEntity<Cliente> atualizarCliente(@PathVariable Integer id, @RequestBody @Valid Cliente cliente){
        //cliente.setId(id);

        return ResponseEntity.ok(service.atualizar(id, cliente));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui um proprietário existente", description = "Exclui definitivamente um proprietário")
    public ResponseEntity<Void> deletarCliente(@PathVariable Integer id){

        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
