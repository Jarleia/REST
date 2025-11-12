// src/main/java/repository/Voorepository.java
package java.repository;

import java.model.Voo;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class Voorepository {
    private List<Voo> voos = new ArrayList<>();
    private Long contadorId = 1L;

    public List<Voo> listar() {
        return voos;
    }

    public Voo adicionar(Voo voo) {
        voo.setId(contadorId++);
        voos.add(voo);
        return voo;
    }

    public Voo alterar(Long id, Voo novoVoo) {
        for (Voo v : voos) {
            if (v.getId().equals(id)) {
                v.setOrigem(novoVoo.getOrigem());
                v.setDestino(novoVoo.getDestino());
                v.setData(novoVoo.getData());
                return v;
            }
        }
        return null;
    }

    public boolean apagar(Long id) {
        return voos.removeIf(v -> v.getId().equals(id));
    }
}
