public class Card {
    private String codigo;
    private String nome;
    private String tipo;
    private String raridade;
    private int quantidade;


    public void setCodigo(String codigo) {
          
        if (codigo != null && !codigo.isEmpty()) {
        
            
            this.codigo = codigo;
        }
    }

    public String getCodigo() {
        return codigo;
    }

    public void setNome(String nome) {

        if (nome!= null && !nome.isEmpty()) {
            this.nome = nome;    
        }


        
    }

    public String getNome() {
        return nome;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
        this.quantidade = quantidade;    
        }else{
            System.out.println("Quantidade invalida");



        }
        
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setRaridade(String raridade) {

        if (raridade != null && !raridade.isEmpty()) {
            this.raridade = raridade;    
        }

        
    }

    public String getRaridade() {
        return raridade;
    }

    public void setTipo(String tipo) {

        if (tipo != null && !tipo.isEmpty()) {
            this.tipo = tipo;    
        }

        
    }

    public String getTipo() {
        return tipo;
    }

    public Card(String codigo,String nome,String tipo,String raridade,int quantidade){

        this.codigo= codigo;
        this.nome = nome;
        this.tipo = tipo;
        this.raridade = raridade;
        this.quantidade = quantidade;

    }

    public void mostrarInfo(){
        System.out.println("codigo: "+codigo);
        System.out.println("nome: "+nome);
        System.out.println("tipo: "+tipo);
        System.out.println("raridade: "+raridade);
        System.out.println("quantidade: "+quantidade);



    }

      @Override
    public String toString() {
        return "Codigo: " + codigo +
               "\nNome: " + nome +
               "\nTipo: " + tipo +
               "\nRaridade: " + raridade +
               "\nQuantidade: " + quantidade + "\n";
    }


}
