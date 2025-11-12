// src/main/java/controller/AdmController.java
package java.controller;

import com.exemplo.model.Administrador;
import com.exemplo.repository.AdministradorRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/administradores")
public class AdministradorController {

    private final AdministradorRepository repo;

    public AdministradorController(AdministradorRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Administrador> listar() {
        return repo.listar();
    }

    @PostMapping
    public Administrador adicionar(@RequestBody Administrador adm) {
        return repo.adicionar(adm);
    }

    @PutMapping("/{id}")
    public Administrador alterar(@PathVariable Long id, @RequestBody Administrador novoAdm) {
        return repo.alterar(id, novoAdm);
    }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) {
        repo.apagar(id);
    }
}
