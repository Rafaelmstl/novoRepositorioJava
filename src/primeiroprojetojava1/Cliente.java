package primeiroprojetojava1;

public class Cliente {
private String nomeCliente;
private int idadeCliente;
private String enderecoCliente;

// pegando propriedades;
    public String getnomeCliente(){
        return this.nomeCliente;
    }
    public int getidadeCliente(){
        return this.idadeCliente;
    };
    public String getenderecoCliente(){
        return this.enderecoCliente;
    };
    //foi resgatado todas as propriedades

    //usando os setters para acessar os getters posteriormente
    public void setnomeCliente(String nomeCliente){
        this.nomeCliente = nomeCliente;
    };
    public  void setenderecoCliente(String enderecoCliente ){
        this.enderecoCliente = enderecoCliente;
    }

    public void setidadeCliente(int idadeCliente){
        this.idadeCliente = idadeCliente;
    };
};



