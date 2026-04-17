package prj1a;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/empresas")
public class EmpresaController {

    private final List<Empresa> empresas = new ArrayList<>();

    public EmpresaController() {
        // Dados da tabela do enunciado
        empresas.add(new Empresa(1, "Empresa Alfa LTDA", "12.345.678/0001-90", "contato@empresa-alfa.com"));
        empresas.add(new Empresa(2, "Beta Comércio ME", "98.765.432/0001-10", "beta@comercio.com"));
        empresas.add(new Empresa(3, "Gamma Serviços S.A.", "11.222.333/0001-44", "servicos@gamma.com"));
        empresas.add(new Empresa(4, "Delta Engenharia", "22.333.444/0001-55", "contato@deltaeng.com"));
        empresas.add(new Empresa(5, "Epsilon Digital", "33.444.555/0001-66", "email@epsilondigital.com"));
    }

    @GetMapping
    public List<Empresa> listar() {
        return empresas;
    }

    @GetMapping("/{id}")
    public Empresa buscar(@PathVariable int id) {
        return empresas.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Empresa criar(@RequestBody Empresa nova) {
        int novoId = empresas.stream().mapToInt(Empresa::getId).max().orElse(0) + 1;
        nova.setId(novoId);
        empresas.add(nova);
        return nova;
    }

    @PutMapping("/{id}")
    public Empresa atualizar(@PathVariable int id, @RequestBody Empresa atualizada) {
        Optional<Empresa> opt = empresas.stream().filter(e -> e.getId() == id).findFirst();
        if (opt.isPresent()) {
            Empresa e = opt.get();
            e.setNome(atualizada.getNome());
            e.setCnpj(atualizada.getCnpj());
            e.setEmailContato(atualizada.getEmailContato());
            return e;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        empresas.removeIf(e -> e.getId() == id);
    }
}