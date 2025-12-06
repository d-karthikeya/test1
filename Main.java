import java.util.*;
import java.util.Scanner;
import java.io.*;

public class Main{
	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter your Name:");
			String name = sc.nextLine();
			StringBuilder namestr = new StringBuilder();
			String hello = "Hello";
			namestr.append(hello);
			namestr.append(name);
			System.out.println("Enter time delay in milliseconds (1s ~ 1000)");
			int delay = sc.nextInt();
			//while(1 == 1){
				
			for(int i = 0; i < namestr.length(); i++){
				System.out.println(namestr.charAt(i));
				
				try{
				
				Thread.sleep(delay);
				}
				catch(InterruptedException e){
					e.printStackTrace();
				}
			}
			//}
	}
}

