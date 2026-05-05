import java.util.*;
public class Javaapplication {
    
//entrada de dados    
    public static int entradadeDados(){
        System.out.println("--- Entrada De Dados ---");
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o Numero: ");
        int numero = input.nextInt();
        return numero;
    }

//Verificar o menor numero entre 2
    public static int menorNumero(int n1, int n2){
        System.out.println("--- Verificar o menor numero ---");
        if(n1 < n2){return n1;}
        else{ return n2; }
        
    }


    public static void imprimir(int menor){
        System.out.println("--- Imprimindo o menor numero ---");
        System.out.println("O Menor Numero é: " + menor);
    }

    public static void main(String[] args) {
        int n1 = entradadeDados();// Aqui o user digita o primeiro valor pra function imprimir funcionar 
        int n2 = entradadeDados();// Aqui o user digita o segundo valor pra function imprimir funcionar 
        int menor = menorNumero(n1, n2);// só funciona se tiver os valores de n1 e n2, como não tem ele sobe e pergunta para as variaveis acima^^
        imprimir(menor);// Puxa a function Imprimir e seleciona a variavel menor







    }

}
