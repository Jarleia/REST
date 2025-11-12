// src/main/java/model/voo.java
package java.model;

public class voo {
    private Long id;
    private String origem;
    private String destino;
    private String data;

    // Construtor, getters e setters
    public voo(Long id, String origem, String destino, String data) {
        this.id = id;
        this.origem = origem;
        this.destino = destino;
        this.data = data;
    }

    public voo() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
}
