
import java.util.Scanner;


 
public class Armstrong {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("Bir sayı giriniz:");
        int sayı=scanner.nextInt();
        System.out.print("Basamak sayısını girin:");
        int basamak=scanner.nextInt();
        int gecici=sayı;
        int toplam=0;
        do{
            int basamak_degeri=gecici%10;
            gecici/=10;
            
            toplam+=Math.pow(basamak_degeri,basamak);
            
        }while(gecici>0);
        
        if(sayı==toplam){
            System.out.println("Bu sayı armstrong sayısıdır.");
        }
        else{
            System.out.println("Bu sayı armstrong sayısı değildir.");
        }

    }
    
}