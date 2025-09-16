
package carrentalsystem;

import java.util.Random;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

public class CarRentalSystem {

    public static void main(String[] args)throws IOException {
        
        
        String[] carType = {"economy", "premium", "seven-seater", "eleven-seater"};
        double[][] price={{100,60},{200,100},{100,80},{200,120}};    

        try {
		FileReader reader = new FileReader("title.txt");
		int data = reader.read();
		while(data != -1) {
			System.out.print((char)data);
			data = reader.read();
		}
		reader.close();
            }
        catch (FileNotFoundException e) {		
	    } 
        catch (IOException e) {			
	    }
       
  
        menu(carType,price);
              
    }
    
    
        public static void menu (String[] carType,double[][] price )throws IOException{
        
            int i;
            Scanner input = new Scanner(System.in);
            
        System.out.println();
        System.out.println(" \t\t\t\t<<<<<<<<<<<<<<<<<<<<<<<<<   MAIN MENU  >>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("                            \t\t\t\t[1] View Cars");
        System.out.println("                            \t\t\t\t[2] Booking");
        System.out.println("                            \t\t\t\t[3] Update prices");
        System.out.println("                            \t\t\t\t[4] Exit");
        System.out.print("                             \t\t\t\tEnter your choice:");
        
        try{
        int choice = input.nextInt();

        
        switch(choice){
            case 1:System.out.println();
                   viewCar(carType,price); break;
            case 2:System.out.println();
                   booking(price,carType); break;
            case 3:System.out.println();
                   update(carType,price); break;
            case 4:try {
		        FileReader reader = new FileReader("end.txt");
		        int data = reader.read();
		        while(data != -1) {
			System.out.print((char)data);
			data = reader.read();
		        }
		        reader.close();
                        }
                       catch (FileNotFoundException e) {		
	                } 
                       catch (IOException e) {			
	                }
                        System.exit(0); 
                        
            default:System.out.println("INVALID!!Please re-entered correct option"); menu(carType,price);    
            }
        }
        catch(InputMismatchException e){
            System.out.println("INVALID!! RESTARTING PROCESS");
            
            for (int j=0;j<5;j++){
                System.out.println();
            }
            menu(carType,price); 
        }
    }
        
        
        public static void viewCar (String[] carType, double[][] price)throws IOException{
            
        System.out.println("Car Type  \t\tDeposit  \tDailyPrice");
        System.out.println("=================================================================");
        
        for (int i = 0; i < 4; i++){
         System.out.print(carType[i]+"  \t\t");   

            for (int j = 0; j < price[i].length; j++) {
                System.out.print(price[i][j] + "  \t\t");
            }
            System.out.println();
        }

        cont(carType, price);
        }

        
        
        public static void booking(double[][] price,String[] carType)throws IOException{
            
            int flag;
            Scanner input = new Scanner (System.in);
            System.out.print("Enter the car type you want to rent:");
            String type = (input.next()).toLowerCase();

            
            switch (type) {
            case "economy":System.out.print("Enter number of days:");
                           int num = input.nextInt();
                           flag=1;
                           details(flag,num,price,carType);    
                           break;
                
            case "premium":System.out.print("Enter number of days:");
                           num = input.nextInt();
                           flag=2;
                           details(flag,num,price,carType);    
                           break;
                
            case "seven-seater":System.out.print("Enter number of days:");
                           num = input.nextInt();
                           flag=3;
                           details(flag,num,price,carType);    
                           break;
                
            case "eleven-seater":System.out.print("Enter number of days:");
                           num = input.nextInt();
                           flag=4;
                           details(flag,num,price,carType);    
                           break;
                
            default:System.out.println("Car not found! Please try again!");
                    booking(price,carType);
            }
            
    }
        
        
        public static double details(int flag,int num, double[][]price, String[] carType)throws IOException{
            
            Scanner input = new Scanner (System.in);
            double total = 0;
            
            if(num<=0){
                System.out.println("Sorry, That's not possible\n\n\n");
                booking(price,carType);
            }
                      
            System.out.println("**********************DETAILS**********************");
            
            total = price[flag-1][0]+(price[flag-1][1]*num);
            
            System.out.println("Deposit \tDailyPrice \tDuration(Days) \tTotal");
            System.out.println(price[flag-1][0]+"   \t"+price[flag-1][1]+"   \t\t"+num+"   \t\t"+total);
            
                System.out.print("Proceed rent?(1:yes 0:No): ");
                int c = input.nextInt();
                
                if(c == 1){
                    try{
                        int mark=flag;
                        System.out.println("Enter customer name: ");
                        String a = (input.next()).toUpperCase();
                        System.out.println("Enter IC number without '-': ");
                        long b = input.nextLong();
                        details(a,b,mark,num,total,carType,price); 
                    }
                    catch(InputMismatchException e){
                        System.out.println("Error! Please re-enter");
                        details(flag,num,price,carType);    
                    }
                    
                }
                else{
                    cont(carType, price);
                }
            
            return total;
        }
        
        
        
        public static void details(String a, long b, int mark, int num, double total,String[] carType, double[][] price)throws IOException{
            
            String type = null;
            System.out.println("**********************RECEIPT**********************");
            
            if (mark==1){
                type="Economy";
            }
            else if (mark==2){
                type="Premium";
            }
            else if(mark==3){
                type="7-Seater";
            }
            else if(mark==4){
                type="11-Seater";
            }
            
            System.out.println("Name \tIC \t\tCarType  \tRegNum \t\tDuration(Days) \tTotal(RM)");
            System.out.print(a+"  \t"+b+" \t"+type+"   \t");
            regNum();
            System.out.println("   \t"+num+"      \t\t"+total);  
            
            cont(carType, price);
    }
        
        
        public static void regNum(){
                
            String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

            for(int i=0; i<3; i++){
		Random r = new Random();
		char c = alphabet.charAt(r.nextInt(alphabet.length()));
                System.out.print(c);
            }
            for(int i=0; i<4; i++){
                System.out.print((int)(Math.random()*10));
            }
                
		
    }
        
        
        public static void update(String[] carType, double[][] price)throws IOException{
            
            int i; 
            String n;
            Scanner input = new Scanner (System.in);
            System.out.println("Enter car type:");
            n = (input.next()).toLowerCase();
            
            int option = 0;
            
            
            for(i=0;i<10;i++){
                
                if(carType[i].equals(n)  ){
                    System.out.printf("Current price is %.2f\n", price[i][1]);
                    System.out.printf("Enter new price for (%s): RM ", carType[i]);
                    price[i][1] = input.nextDouble();
                    System.out.printf("\n");
            
                    option = 1;
                    break;
                }
            if(option==0){
                System.out.printf("The car type is not found. Please make sure the type is correct.\n\n");
                update(carType,price);
            }
            }
            

            cont(carType, price);
    }

        
        public static void cont(String[] carType, double[][] price) throws IOException{
            
            try{
                System.out.println("Continue? 0:No 1:Yes");
                Scanner input = new Scanner (System.in);
                int cont = input.nextInt();
        
                switch (cont){
                case 0: try {
		        FileReader reader = new FileReader("end.txt");
		        int data = reader.read();
		        while(data != -1) {
			System.out.print((char)data);
			data = reader.read();
		        }
		        reader.close();
                        }
                       catch (FileNotFoundException e) {		
	                } 
                       catch (IOException e) {			
	                }
                        System.exit(0); break;
                        
                        
                case 1: menu(carType,price); break;
                
                default:System.out.println("Error! Invalid input!"
                        + ""); cont(carType, price);
        }
            }
            catch(InputMismatchException e){
                System.out.println("Error, unknown asnwer!");
                cont(carType, price);
            }       
            
       }
 }
    

