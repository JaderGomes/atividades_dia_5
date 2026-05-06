package acc.br.consumo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import acc.br.consumo.model.Endereco;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}