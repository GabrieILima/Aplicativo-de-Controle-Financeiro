package model.pessoa;

public class Pessoa {
    private Long id;
    private String nomePessoa;
    private String email;

    public void setPessoa(String nome){
        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Valor inválido");
        }
        this.nomePessoa = nome;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getPessoa(){
        return nomePessoa;
    }
    public String getEmail(){
        return email;
    }
    public Long getId(){
        return id;
    }

    public Pessoa (String nome, String email){
        setPessoa(nome);
        setEmail(email);
    }

    public Pessoa (Long id, String nomePessoa, String email){
        this.id = id;
        this.nomePessoa = nomePessoa;
        this.email = email;
    }
}
