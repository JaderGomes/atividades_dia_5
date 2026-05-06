package acc.br.consumo.interfaces;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import acc.br.consumo.model.Endereco;

@FeignClient(url = "https://viacep.com.br/ws", name = "viaCepClient")
public interface ViaCepClient {

    @GetMapping("/{cep}/json")
    Endereco buscarCep(@PathVariable String cep);
}