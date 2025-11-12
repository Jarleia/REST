// src/main/java/controller/VooController.java
package java.controller;

import com.exemplo.model.Voo;
import com.exemplo.repository.VooRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/voos")
public class VooController {

    private final VooRepository vooRepository;

    public VooController(VooRepository vooRepository) {
        this.vooRepository = vooRepository;
    }

    @GetMapping
    public List<Voo> listar() {
        return vooRepository.listar();
    }

    @PostMapping
    public Voo adicionar(@RequestBody Voo voo) {
        return vooRepository.adicionar(voo);
    }

    @PutMapping("/{id}")
    public Voo alterar(@PathVariable Long id, @RequestBody Voo voo) {
        return vooRepository.alterar(id, voo);
    }

    @DeleteMapping("/{id}")
    public void apagar(@PathVariable Long id) {
        vooRepository.apagar(id);
    }
}
