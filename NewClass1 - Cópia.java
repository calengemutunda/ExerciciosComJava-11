/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author otavio
 */import java.util.Scanner;
public class NewClass1 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a idade da mãe: ");
        int idadeMae = scanner.nextInt();

        System.out.print("Digite a idade do primeiro filho: ");
        int idadeFilho1 = scanner.nextInt();

        System.out.print("Digite a idade do segundo filho: ");
        int idadeFilho2 = scanner.nextInt();

        int idadeFilho3 = calcularIdadeFilhoMaisVelho(idadeMae, idadeFilho1, idadeFilho2);

        System.out.println("A idade do filho mais velho é: " + idadeFilho3);
    }

    public static int calcularIdadeFilhoMaisVelho(int idadeMae, int idadeFilho1, int idadeFilho2) {
        int idadeFilho3 = idadeMae - (idadeFilho1 + idadeFilho2);
        return Math.max(Math.max(idadeFilho1, idadeFilho2), idadeFilho3);
    }
}
    
    
    
    

