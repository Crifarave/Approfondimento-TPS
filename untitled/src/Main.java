//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Avatar giannitto = new Avatar("RIccardo", "banana", 0);

        try{
            giannitto.attacca();
        }catch (AttaccoFallitoException att){
            System.out.println(att.getMessage());
        }



        try{
            PostazioneRDA p = new PostazioneRDA(10, 30, 0);
            p.difesa(giannitto.getForzaAttacco());
        }catch (DifesaInsufficenteException | UnobtaniumEsauritoException dio){
            System.out.println(dio.getMessage());
        }
    }
}