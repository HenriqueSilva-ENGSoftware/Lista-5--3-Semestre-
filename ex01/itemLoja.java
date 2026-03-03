abstract class itemLoja implements Vendavel{
   private int id;
   private String nome;
   private double preco;
   
   public itemLoja(int id, String nome, double preco) {
       this.id = id;
       this.nome = nome;
       this.preco = preco;
   }

   public String getNome() {
       return nome;
   }

   @Override
   public double getPreco() {
       return preco;
   }
   
   @Override
   public String toString() {
         return nome + " - R$ " + preco;
    }     

}
