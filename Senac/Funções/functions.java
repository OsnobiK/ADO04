import java.util.Scanner;

public class functions{

    public static String getNome(){
        //System.out.println("SEM VOID POIS TEM QUE TER RETORNO");
    Scanner input = new Scanner(System.in); 
    System.out.println("Nome: ");
    String nomee = input.next();
    return nomee;
    }

    public static void hello(String nome){
        //System.out.println(" COM VOID, POIS NAO TEM RETORNO");
        
        System.out.println("Ola, " + nome);
    }
    public static void main(String[] args) {
    String nome;
    
    
    do { 
        nome = getNome();
        if(nome.equalsIgnoreCase("x"))
        {   System.out.println("ACABOU BETINHA");
            break;
        }
        hello(nome);


    } while (!nome.equalsIgnoreCase("x"));




}
}
