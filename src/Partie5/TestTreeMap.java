package Partie5;

import java.util.*;
import java.util.Map.Entry;
public class TestTreeMap {
	public static void main (String[]args){
		
		TreeMap<Integer,String> E = new TreeMap<>();
		E.put(10, "Asma");
		E.put(86, "Hiba");
		E.put(105, "Niama");
		E.put(65, "Siham");
		E.put(55, "Khalid");
		for (Entry<Integer, String> entry : E.entrySet()) {
		    System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
		
		
		System.out.println("Premier:"+ E.firstEntry());
		System.out.println("Denier:"+ E.lastEntry());
		 
		
		
		for (Map.Entry<Integer, String> entry : E.entrySet()) {
			if(entry.getKey()> 100) {
				System.out.println(entry.getKey() + " -> " + entry.getValue());
				
			
		}
		
	}

}
}
