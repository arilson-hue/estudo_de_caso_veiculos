package br.com.unifecaf.estudo_caso.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import br.com.unifecaf.estudo_caso.model.Veiculo;
import br.com.unifecaf.estudo_caso.repository.VeiculoRepository;

@Service
public class VeiculoServices {

    @Autowired
    private VeiculoRepository veiculoRepository;

    //  Listar todos os veículos ou filtrar por parametros
    public List<Veiculo> listarVeiculos() {
        return veiculoRepository.findAll();
    }

    //  Cadastrar novo veículo
    public Veiculo salvarVeiculo(Veiculo veiculo) {
        return veiculoRepository.save(veiculo);
    }

    //  Atualizar informações do veículo
    public Veiculo atualizarVeiculo(int id, Veiculo veiculoAtualizado) {
        Optional<Veiculo> veiculoExistente = veiculoRepository.findById(id);

        if (veiculoExistente.isPresent()) {
         Veiculo veiculo = veiculoExistente.get();
            veiculo.setMarca(veiculoAtualizado.getMarca());
            veiculo.setModelo(veiculoAtualizado.getModelo());
            veiculo.setAno(veiculoAtualizado.getAno());
            veiculo.setCor(veiculoAtualizado.getCor());
            veiculo.setPreco(veiculoAtualizado.getPreco());
            veiculo.setQuilometragem(veiculoAtualizado.getQuilometragem());
            veiculo.setStatus(veiculoAtualizado.getStatus());
            return veiculoRepository.save(veiculo);


        } else {
            throw new RuntimeException("Veículo não encontrado com o ID: " + id);
        }
    }

    //  Deletar veículo
    public boolean deletarVeiculo(int id) {
        if (veiculoRepository.existsById(id)) {
            veiculoRepository.deleteById(id);
        } else {
            throw new RuntimeException("Veículo não encontrado com o ID: " + id);
        }
        return false;
    }

    public Veiculo salvar(Veiculo veiculo) {
       
        throw new UnsupportedOperationException("Unimplemented method 'salvar'");
    }

    public Veiculo buscarPorId(int id) {
        
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorId'");
    }
}
