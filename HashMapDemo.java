import java.util.HashMap;

public class HashMapDemo {

	public static void main(String[] args) {
		HashMap<String, String> colores= new HashMap<String, String>();
		colores.put("RED", "#FF0000");
		colores.put("GREEN", "#00FF00");
		colores.put("BLUE", "#0000FF");
		colores.put("WHITE", "#FFFFFF");
		colores.put("BLACK", "#000000");
		colores.put("CYAN", "#00FFFF");
		colores.put("YELLOW", "#FFFF00");
		colores.put("FUCHSIA", "#FF00FF");
		
		System.out.println(colores.put("Navy","#000080"));//null
		System.out.println(colores.put("Navy","#000088")); //#000080

		System.out.println(colores.size()); //9
		System.out.println(colores.get("YELLOW")); //#FFFF00
		
		//for each
		
		for (String key:colores.keySet()) {
			System.out.println(key +": "+ colores.get(key));
			
		}//for each
		for (String value:colores.keySet()) {
			System.out.println(value +": "+ colores.get(value));
			
		}//for each
		
//		colores.forEach((clave, valor) -> {
//		    System.out.println(clave + " = " + valor);
//		});
//		
	}//main

}//class
