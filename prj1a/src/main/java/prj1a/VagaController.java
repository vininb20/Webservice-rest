package prj1a;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/vagas")
public class VagaController {

    private final List<Vaga> vagas = new ArrayList<>();

    public VagaController() {
        // Dados da tabela do enunciado
        vagas.add(new Vaga(1, "Desenvolvedor Java", 
            "Atuação em projetos backend com Java e Spring. Experiência desejada em APIs REST.", 
            LocalDate.of(2025, 10, 1), true, 1));

        vagas.add(new Vaga(2, "Analista de Suporte Técnico", 
            "Suporte a clientes, resolução de chamados e participação em treinamentos internos.", 
            LocalDate.of(2025, 9, 27), true, 2));

        vagas.add(new Vaga(3, "Engenheiro de Software", 
            "Desenvolvimento de soluções para sistemas corporativos, integração e automação.", 
            LocalDate.of(2025, 10, 3), true, 3));

        vagas.add(new Vaga(4, "Analista de Dados", 
            "Manipulação e análise de grandes volumes de dados. Conhecimentos de SQL e Python.", 
            LocalDate.of(2025, 9, 18), true, 4));

        vagas.add(new Vaga(5, "Designer Digital", 
            "Criação de materiais gráficos, UX/UI e participação em campanhas de marketing.", 
            LocalDate.of(2025, 9, 30), false, 5));

        vagas.add(new Vaga(6, "Consultor de Projetos", 
            "Elaboração e acompanhamento de projetos empresariais e treinamentos.", 
            LocalDate.of(2025, 10, 6), true, 1));

        vagas.add(new Vaga(7, "Programador Full Stack", 
            "Desenvolvimento de aplicações web frontend e backend com foco em automação.", 
            LocalDate.of(2025, 10, 4), true, 2));
    }

    @GetMapping
    public List<Vaga> listar() {
        return vagas;
    }

    @GetMapping("/{id}")
    public Vaga buscar(@PathVariable int id) {
        return vagas.stream()
                .filter(v -> v.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Vaga criar(@RequestBody Vaga nova) {
        int novoId = vagas.stream().mapToInt(Vaga::getId).max().orElse(0) + 1;
        nova.setId(novoId);
        vagas.add(nova);
        return nova;
    }

    @PutMapping("/{id}")
    public Vaga atualizar(@PathVariable int id, @RequestBody Vaga atualizada) {
        Optional<Vaga> opt = vagas.stream().filter(v -> v.getId() == id).findFirst();
        if (opt.isPresent()) {
            Vaga v = opt.get();
            v.setTitulo(atualizada.getTitulo());
            v.setDescricao(atualizada.getDescricao());
            v.setPublicacao(atualizada.getPublicacao());
            v.setAtivo(atualizada.isAtivo());
            v.setIdEmpresa(atualizada.getIdEmpresa());
            return v;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        vagas.removeIf(v -> v.getId() == id);
    }
}