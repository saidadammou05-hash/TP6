package Partie2;
import java.util.LinkedList;
public class testLinkedList {
	public static void main (String[] args) {
		
		
		LinkedList<Client> File = new  LinkedList<>();
		  File.add(new Client(1, "Siham"));
	      File.add(new Client(2, "Asma"));
	      File.add(new Client(3, "Aya"));
	      
	  	for(Client c :File) {
			
			System.out.println(c);
			}
	      
	    	File.poll();
	    	File.addLast (new Client(4, "Karim"));
	    	
	    	System.out.println("first: " + File.peek());
	      

	}

}
