package acc.br.consumo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import acc.br.consumo.model.Endereco;
import acc.br.consumo.service.CepService;

@RestController
@RequestMapping("/api")
public class CepRestController {

    @Autowired
    private CepService cepService;

    @GetMapping("/cep/{cep}")
    public ResponseEntity<Endereco> getCep(@PathVariable String cep) {

        Endereco endereco = cepService.buscarEnderecoPorCep(cep);

        if (endereco == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(endereco);
    }
}