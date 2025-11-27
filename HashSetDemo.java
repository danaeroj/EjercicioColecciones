import java.util.HashSet;

public class HashSetDemo {

	public static void main(String[] args) {
		HashSet<String> autos = new HashSet<String>();
		
		System.out.println(autos.add("Volvo"));
		System.out.println(autos.add("BMW"));
		System.out.println(autos.add("VM"));
		System.out.println(autos.add("Ford"));
		System.out.println(autos.add("Audi"));
		System.out.println(autos.add("BYD"));
		
		System.out.println(autos.size());
		//autos.clear()	;
		System.out.println(autos.isEmpty());
		System.out.println(autos.contains("Audi"));
//		//foreach
//		for (String auto : autos) {
//			System.out.println(auto);
//		}//for each
		
		autos.forEach((marca)-> mostrarMarcas(marca));
		HashSet<String> pc =new HashSet<String> ();
		pc.add("Lenovo"); pc.add("HP");pc.add("DELL");
		pc.add("Toshiba"); pc.add("Gateway"); pc.add("Acer");
		pc.add("Asus"); pc.add("Mac"); pc.add("MSI");
		
		pc.forEach((marca)-> mostrarMarcas(marca));
	
	}//main

	private static void  mostrarMarcas(String marca) {
		System.out.println("+--------------------------------+");
		System.out.println("|          "+ marca.toUpperCase());
		System.out.println("+--------------------------------+");
		
	}//mostrarMarcas

}//class
