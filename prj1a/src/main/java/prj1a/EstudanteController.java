package prj1a;

import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    private final List<Estudante> estudantes = new ArrayList<>();

    public EstudanteController() {
        // Dados da tabela do enunciado
        estudantes.add(new Estudante(1, "Ana Paula Souza", "ana.souza@email.com", LocalDate.of(2002, 3, 15), 2020));
        estudantes.add(new Estudante(2, "Carlos Henrique Lima", "carlos.lima@email.com", LocalDate.of(2001, 10, 22), 2019));
        estudantes.add(new Estudante(3, "Fernanda Oliveira", "fernanda.oliveira@email.com", LocalDate.of(2003, 7, 5), 2021));
        estudantes.add(new Estudante(4, "Lucas Pereira", "lucas.pereira@email.com", LocalDate.of(2002, 4, 11), 2020));
        estudantes.add(new Estudante(5, "Gabriela Martins", "gabriela.martins@email.com", LocalDate.of(2001, 12, 25), 2019));
        estudantes.add(new Estudante(6, "Rafael Costa", "rafael.costa@email.com", LocalDate.of(2000, 9, 13), 2018));
        estudantes.add(new Estudante(7, "Juliana Silva", "juliana.silva@email.com", LocalDate.of(2002, 6, 18), 2020));
        estudantes.add(new Estudante(8, "Marcos Vinicius", "marcos.vinicius@email.com", LocalDate.of(2003, 1, 30), 2021));
        estudantes.add(new Estudante(9, "Camila Azevedo", "camila.azevedo@email.com", LocalDate.of(2001, 11, 8), 2019));
        estudantes.add(new Estudante(10, "Felipe Cardoso", "felipe.cardoso@email.com", LocalDate.of(2000, 8, 27), 2018));
    }

    @GetMapping
    public List<Estudante> listar() {
        return estudantes;
    }

    @GetMapping("/{id}")
    public Estudante buscar(@PathVariable int id) {
        return estudantes.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @PostMapping
    public Estudante criar(@RequestBody Estudante nova) {
        int novoId = estudantes.stream().mapToInt(Estudante::getId).max().orElse(0) + 1;
        nova.setId(novoId);
        estudantes.add(nova);
        return nova;
    }

    @PutMapping("/{id}")
    public Estudante atualizar(@PathVariable int id, @RequestBody Estudante atualizada) {
        Optional<Estudante> opt = estudantes.stream().filter(e -> e.getId() == id).findFirst();
        if (opt.isPresent()) {
            Estudante e = opt.get();
            e.setNome(atualizada.getNome());
            e.setEmail(atualizada.getEmail());
            e.setNascimento(atualizada.getNascimento());
            e.setAnoIngresso(atualizada.getAnoIngresso());
            return e;
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id) {
        estudantes.removeIf(e -> e.getId() == id);
    }
}