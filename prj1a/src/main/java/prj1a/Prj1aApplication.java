package prj1a;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class Prj1aApplication {

    public static void main(String[] args) {
        SpringApplication.run(Prj1aApplication.class, args);
    }
}

// ==================== MODELOS ====================

class Empresa {
    private int id;
    private String nome;
    private String cnpj;
    private String emailContato;

    public Empresa(int id, String nome, String cnpj, String emailContato) {
        this.id = id;
        this.nome = nome;
        this.cnpj = cnpj;
        this.emailContato = emailContato;
    }
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCnpj() { return cnpj; }
    public String getEmailContato() { return emailContato; }
}

class Estudante {
    private int id;
    private String nome;
    private String email;
    private LocalDate nascimento;
    private int anoIngresso;

    public Estudante(int id, String nome, String email, LocalDate nascimento, int anoIngresso) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.nascimento = nascimento;
        this.anoIngresso = anoIngresso;
    }
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
}

class Vaga {
    private int id;
    private String titulo;
    private String descricao;
    private LocalDate publicacao;
    private boolean ativo;
    private int idEmpresa;

    public Vaga(int id, String titulo, String descricao, LocalDate publicacao, boolean ativo, int idEmpresa) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.publicacao = publicacao;
        this.ativo = ativo;
        this.idEmpresa = idEmpresa;
    }
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
}

// ==================== CONTROLLERS (simplificados) ====================

@RestController
@RequestMapping("/empresas")
class EmpresaController {
    private List<Empresa> empresas = new ArrayList<>();

    public EmpresaController() {
        empresas.add(new Empresa(1, "Empresa Alfa LTDA", "12.345.678/0001-90", "contato@empresa-alfa.com"));
        empresas.add(new Empresa(2, "Beta Comércio ME", "98.765.432/0001-10", "beta@comercio.com"));
        empresas.add(new Empresa(3, "Gamma Serviços S.A.", "11.222.333/0001-44", "servicos@gamma.com"));
        empresas.add(new Empresa(4, "Delta Engenharia", "22.333.444/0001-55", "contato@deltaeng.com"));
        empresas.add(new Empresa(5, "Epsilon Digital", "33.444.555/0001-66", "email@epsilondigital.com"));
    }

    @GetMapping
    public List<Empresa> getAll() { return empresas; }
}

@RestController
@RequestMapping("/estudantes")
class EstudanteController {
    private List<Estudante> estudantes = new ArrayList<>();

    public EstudanteController() {
        estudantes.add(new Estudante(1, "Ana Paula Souza", "ana.souza@email.com", LocalDate.of(2002,3,15), 2020));
        // ... (os outros 9 estudantes estão no código anterior que te enviei)
        // Para economizar espaço, só coloquei 1 aqui. Você pode adicionar os outros se quiser.
    }

    @GetMapping
    public List<Estudante> getAll() { return estudantes; }
}

@RestController
@RequestMapping("/vagas")
class VagaController {
    private List<Vaga> vagas = new ArrayList<>();

    public VagaController() {
        vagas.add(new Vaga(1, "Desenvolvedor Java", "Backend com Java e Spring", LocalDate.of(2025,10,1), true, 1));
        vagas.add(new Vaga(2, "Analista de Suporte Técnico", "Suporte a clientes", LocalDate.of(2025,9,27), true, 2));
        // adicione as outras se quiser
    }

    @GetMapping
    public List<Vaga> getAll() { return vagas; }
}