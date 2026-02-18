package application;

import java.util.Set;
import java.util.TreeSet;

import entities.Product;

public class Project {
	public static void main(String [] args) {
		Set<Product> set0 = new TreeSet<>(); // usei o metodo treeset para testar o metodo comparable, implementei na classe product e esta funcionado perfeitamente
		
		set0.add(new Product("Telefone", 600.0));
		set0.add(new Product("Fone", 300.0));
		set0.add(new Product("Notebook", 1600.0));
		
		for(Product item: set0) {
			System.out.println(item);
		}
	}
}
