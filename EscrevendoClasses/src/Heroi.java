public class Heroi {
    
    private String nome;
    private int idade;
    private String tipo;
    private String ataque;

    public Heroi(String nome, int idade, String tipo) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
        
        if(tipo == "guerreiro"){
            ataque = "espada";
        } else if(tipo == "mago"){
            ataque = "magia";
        } else if(tipo == "monge"){
            ataque = "artes marciais";
        } else if(tipo == "ninja"){
            ataque = "shuriken";
        }
    }

    public void atacar(){
        System.out.printf("O %s %s atacou usando %s", tipo, nome, ataque);
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
}
