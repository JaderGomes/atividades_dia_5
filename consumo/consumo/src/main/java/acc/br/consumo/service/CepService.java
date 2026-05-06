package acc.br.consumo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import acc.br.consumo.interfaces.ViaCepClient;
import acc.br.consumo.model.Endereco;

@Service
public class CepService {

    @Autowired
    private ViaCepClient viaCepClient;

    public Endereco buscarEnderecoPorCep(String cep) {
        return viaCepClient.buscarCep(cep);
    }
}