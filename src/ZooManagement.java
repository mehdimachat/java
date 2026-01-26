import java.util.Scanner;
public class ZooManagement {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        String zooName;
        do {
            System.out.print("Entrer le nom du zoo : ");
            zooName= scanner.nextLine();
            if(zooName.isEmpty()) {
             System.out.println("Le nom ne peut pas être vide.");
            }

        }while(zooName.isEmpty());
        int nbrCages;
        do{
         System.out.print("entrer le nombres de cages : ");
         while(!scanner.hasNextInt()){
             System.out.print("Entrer un entier.");
             scanner.next();
         }
         nbrCages = scanner.nextInt();
         if(nbrCages <= 0){
             System.out.println("Le nombre de cages doit être positif.");
         }
        }while(nbrCages <= 0);
        System.out.println(zooName + " comporte " + nbrCages + " cages.");
        scanner.close();
    }
}
