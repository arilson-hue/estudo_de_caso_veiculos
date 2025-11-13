package br.com.unifecaf.estudo_caso.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import br.com.unifecaf.estudo_caso.model.Veiculo;
import br.com.unifecaf.estudo_caso.services.VeiculoServices;

@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/api/veiculos")
public class VeiculoController {

    @Autowired
    private VeiculoServices veiculoServices;

    // Listar todos os veículos
    @GetMapping("/listar")
    public ResponseEntity<List<Veiculo>> listarTodos() {
        List<Veiculo> veiculos = veiculoServices.listarVeiculos();
        return ResponseEntity.ok(veiculos);
    }

    // Buscar veículo por ID
    @GetMapping("/{id}")
    public ResponseEntity<Veiculo> buscarPorId(@PathVariable int id) {
        Veiculo veiculo = veiculoServices.buscarPorId(id);
        if (veiculo != null) {
            return ResponseEntity.ok(veiculo);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    //  Cadastrar novo veículo
    @PostMapping("/cadastrar")
    public ResponseEntity<Veiculo> cadastrar(@RequestBody Veiculo veiculo) {
        Veiculo novoVeiculo = veiculoServices.salvar(veiculo);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoVeiculo);
    }

    //  Atualizar veículo existente
    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Veiculo> atualizar(@PathVariable int id, @RequestBody Veiculo veiculoAtualizado) {
        Veiculo atualizado = veiculoServices.atualizarVeiculo(id, veiculoAtualizado);
        if (atualizado != null) {
            return ResponseEntity.ok(atualizado);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    //  Deletar veículo
    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletar(@PathVariable int id) {
        boolean deletado = veiculoServices.deletarVeiculo(id);
        if (deletado) {
            return ResponseEntity.ok("Veículo removido com sucesso!");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Veículo não encontrado para exclusão.");
        }
    }
}
