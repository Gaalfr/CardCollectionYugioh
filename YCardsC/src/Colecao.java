import java.util.ArrayList;


public class Colecao {

    private ArrayList<Card> cards;
    
    public Colecao(){

        cards = new ArrayList<>();
    }

    public void ADDCard(Card card){
        cards.add(card);
        System.out.println("Card adicionado !");

    }

    public void listarCards(){

        if (cards.isEmpty()) {


            System.out.println("nenhum card");
            return;
        }
        int i =1;
for (Card card : cards) {
            System.out.println(i++ +"° card");

                System.out.println(card);

    
        }



    }


    public Card buscarCod(String codigo){
        for (Card card : cards) {
            if (card.getCodigo().equalsIgnoreCase(codigo)) {
                return card;
                
            }
            
        }
return null;




    }
    
    
    
}
