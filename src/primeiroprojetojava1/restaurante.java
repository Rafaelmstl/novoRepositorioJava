package primeiroprojetojava1;

public class restaurante {


 public  static void main(String[] args) {
      Cliente c = new Cliente();
      c.setenderecoCliente("Rua 3, Nº867, Bairro : jardim esperança");
      c.setnomeCliente("Rafael Gomes Rodrigues");
      c.setidadeCliente(28);
      String maiorIdade = "Maior de idade";

      System.out.println("olá " + c.getnomeCliente()+ " "+ "você tem "+c.getidadeCliente()+" " +"e voce mora no " + c.getenderecoCliente());

};
};

