// src/main/java/repository/Admrepository.java
package java.repository;

import repository.model.Administrador;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class Admepository {
    private List<Administrador> administradores = new ArrayList<>();
    private Long contadorId = 1L;

    public List<Administrador> listar() {
        return administradores;
    }

    public Administrador adicionar(Administrador adm) {
        adm.setId(contadorId++);
        administradores.add(adm);
        return adm;
    }

    public Administrador alterar(Long id, Administrador novoAdm) {
        for (Administrador a : administradores) {
            if (a.getId().equals(id)) {
                a.setNome(novoAdm.getNome());
                a.setEmail(novoAdm.getEmail());
                return a;
            }
        }
        return null;
    }

    public boolean apagar(Long id) {
        return administradores.removeIf(a -> a.getId().equals(id));
    }
}
