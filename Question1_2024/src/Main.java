import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);


        String[]cities ={"Cape Town","Jozi","PE"};
        String[]Type={"Car","Motor Bike"};
        int[][]accidents=new int[cities.length][Type.length];

        for (int i =0;i< cities.length;i++){
            for (int x=0;x<Type.length;x++){
                System.out.println("Enter the number of "+Type[x]+"Accidents for "+ cities[i]+":");
                accidents[i][x]= sc.nextInt();
            }
        }
        int []totals= new int[cities.length];
        int maxAccidents=0;
        String maxCity="";

        for (int i =0;i<cities.length;i++){
            totals[i]=accidents[i][0]+accidents[i][1];
            if (totals[i]>maxAccidents){
                maxAccidents=totals[i];
            }
            maxCity=cities[i];
        }



        System.out.println(" ");
        System.out.println("ROAD ACCIDENTS REPORT");
        System.out.println(" ");
        System.out.printf("%18s%18s\n","CAR","Motor Bike");

        for (int i =0;i<cities.length;i++){
            System.out.printf("%-10s%18d%18d\n",cities[i],accidents[i][0],accidents[i][1]);
        }

        System.out.println(" ");
        System.out.println("ROAD ACCIDENT TOTALS FOR EACH CITY");
        System.out.println(" ");

        for (int i=0;i<cities.length;i++){
            System.out.printf("%-10s%10d\n",cities[i],totals[i]);
        }

        System.out.println("CITY WITH THE MOST VEHICLE ACCIDENTS:"+maxCity);
    }
}
