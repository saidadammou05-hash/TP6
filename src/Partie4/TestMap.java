package Partie4;
import java.util.HashMap;

public class TestMap {
	public static void main (String[] args) {
		HashMap<String,Double> notes = new HashMap<>();
		
		notes.put("Saida", 18.5);
		notes.put("khadija",15.5);
		notes.put("fatiHa", 16.5);
		
		for (HashMap.Entry<String, Double> e : notes.entrySet()) {
		    System.out.println(e.getKey() + " : " + e.getValue());
		}
		
		System.out.println("note Saida:"+ notes.get("Saida"));
		
		notes.put("khadija",16.5);

		for (HashMap.Entry<String, Double> e : notes.entrySet()) {
		    System.out.println(e.getKey() + " : " + e.getValue());
		}
		notes.remove("fatiHa");
		
		
		 double S= 0;
		 for (double n : notes.values()) {
			 S+= n;
			
	} 
		 System.out.println("Moyenne:"+ S/notes.size());

}
}
