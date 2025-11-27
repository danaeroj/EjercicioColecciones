import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {
		ArrayList<Integer> numeros = new ArrayList();
		
		numeros.add(35);       numeros.add(33);    numeros.add(42);
		numeros.add(10);       numeros.add(14);    numeros.add(19);
		numeros.add(27);       numeros.add(44);    
		numeros.add(26);       numeros.add(31);    numeros.add(33);  
		
		System.out.println(numeros); //
		System.out.println(numeros.size()); //11
		System.out.println(numeros.get(0));//35 
		System.out.println(numeros.get(5));//19 
		//numeros.clear();
		System.out.println(numeros.isEmpty());//false
		System.out.println(numeros.indexOf(33));//1
		System.out.println(numeros.lastIndexOf(33));//10
		
//		for (Integer num: numeros) {
//			if ((num%2)==0) {
//				System.out.println(num + " es par");
//			} else {
//				System.out.println(num + " es impar");
//			}//else
//		}//foreach
		
		numeros.forEach((num)-> imprimirParesImpares(num));
		
	}//main

	private static void  imprimirParesImpares(Integer num) {
		
			if ((num%2)==0) {
				System.out.println(num + " es par");
			} else {
				System.out.println(num + " es impar");
			}//else
		
	
		
	}//imprimirPareaImpares

}//class
