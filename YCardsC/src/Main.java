import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

       

        Card card_1 =new Card("YSKR-EN028",
        "Dark hole",
        "Spell",
        "common",
        1
        );


        card_1.mostrarInfo();

 Colecao colecao = new Colecao();
        ArrayList<Card> cardsIniciais = DadosCardsPreenchido.carregarCardsIniciais();
         for (Card c : cardsIniciais) {
            colecao.ADDCard(c);
        }
 colecao.listarCards();
        Card card0 = new Card(
            "LOB-001",
            "Dragão Branco de Olhos Azuis",
            "Monstro Normal",
            "Ultra Rare",
            1
        );

        colecao.ADDCard(card0);
            colecao.ADDCard(card_1);
        System.out.println(card0);


        colecao.listarCards();
 Card encontrado = colecao.buscarCod("LOB-001");
if (encontrado != null) {
     System.out.println("encontrado:");
       System.out.println(encontrado);
}else{

   System.out.println("card não encontrado");

}

    }
}