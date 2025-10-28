package Javaproject;

import java.util.List;

public class MainProjectjava {
	public static void main(String[] args) {
		List<Project> ListOfProducts = Manager.getData();

		Manager manager = new Manager();
		System.out.println(manager.ListOfProByPrice(ListOfProducts));
		System.out.println(manager.countProjectsByPrice(ListOfProducts));
		System.out.println(manager.filterMultipleProjectsByPrice(ListOfProducts));
		System.out.println(manager.sortedProjectsByPrice(ListOfProducts));
		System.out.println(manager.getPriceWithMostProjects(ListOfProducts));

	}

}
