import java.util.Scanner;

public class ex1_meses {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
      System.out.print("digete um numero de 1 a 12: ");
        int numero = sc.nextInt();
         switch (numero) {
           case 1:
                  System.out.println("janeiro");   
           break;
           case 2:
                  System.out.println("fevereiro");
           break;
           case 3:
                  System.out.println("março");
           break;
           case 4:
                  System.out.println("abril");
           break;
           case 5:
                  System.out.println("maio");
           break;
           case 6:
                  System.out.println("junho");
           break;
           case 7:
                  System.out.println("julho");
           break;
           case 8:
                  System.out.println("agosto");
           break;
           case 9:
                  System.out.println("setembro");
           break;
           case 10:
                  System.out.println("outubro");
           break;
           case 11:
                  System.out.println("novembro");
           case 12:
                  System.out.println("dezembro");
           break;
           default:

}
sc.close();
    }
}