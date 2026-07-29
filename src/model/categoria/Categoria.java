package model.categoria;

public class Categoria {

    private Long id;
    private String nome;
    private String cor;
    private String icone;
    private boolean ativa;

    public void setNome(String nome){
        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome da categoria obrigatório");
        }
            this.nome = nome;
    }

    public void setCor(String cor){
        this.cor=cor;
    }
    public void setIcone(String icone){
        this.icone=icone;
    }

    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }

    public String getNome(){
        return nome;
    }
    public String getCor(){
        return cor;
    }
    public String getIcone(){
        return icone;
    }
    public Long getId(){
        return id;
    }
    public boolean isAtiva(){
        return ativa;
    }

    public Categoria (String nome, String cor, String icone){
        setNome(nome);
        setCor(cor);
        setIcone(icone);
        this.ativa=true;
    }

    public Categoria(Long id,String nome, String cor, String icone, boolean ativa){
        this(nome, cor, icone);
        this.id = id;
        this.ativa = ativa;
    }

}
