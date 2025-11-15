
    import java.util.Scanner;
    public class NewClass233 {
        
        
    public static void main (String[]args){
        
    Scanner leia = new Scanner (System.in);
    
    int a,m,d, n;
    
    
    System.out.println("Digite o numero: ");
    n = leia.nextInt();
    
    
    a=(n/365);
    n=(n%365);
    
    
    m=(n/30);
    m=(m%30);
    
    
    
    System.out.println("%d "+a );
    System.out.println("MES: "+m );
    //System.out.println("DIA: "+d );
    
    
    }
    
    }