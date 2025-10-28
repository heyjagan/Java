package Javaproject;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class Manager {

	public static List<Project> getData() {
		List<Project> ListOfProducts = new ArrayList<>();
		try (Connection conn = Dbconnectionvalues.getConnection()) {
			Statement state = conn.createStatement();
			ResultSet rs = state.executeQuery("SELECT * FROM Project");

			while (rs.next()) {
				Project pro = new Project(rs.getInt("id"), rs.getString("title"), rs.getString("description"),
						rs.getString("category"), rs.getDouble("price"), rs.getDouble("discountPercentage"),
						rs.getDouble("rating"), rs.getInt("stock"), rs.getString("brand"), rs.getString("sku"),
						rs.getDouble("weight"), rs.getString("warrantyInformation"),
						rs.getString("shippingInformation"), rs.getString("availabilityStatus"),
						rs.getString("returnPolicy"), rs.getInt("minimumOrderQuantity"), rs.getString("thumbnail"));

				ListOfProducts.add(pro);
			}
			return ListOfProducts;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return ListOfProducts;

	}

	public Map<Double, List<Project>> ListOfProByPrice(List<Project> ListOfProducts) {
		Map<Double, List<Project>> result = ListOfProducts.stream().collect(Collectors.groupingBy(Project::getPrice));
		return result;

	}

	public Map<Double, Long> countProjectsByPrice(List<Project> listOfProducts) {
		return listOfProducts.stream().collect(Collectors.groupingBy(Project::getPrice, Collectors.counting()));
	}

	public Map<Double, List<Project>> filterMultipleProjectsByPrice(List<Project> listOfProducts) {
		return listOfProducts.stream().collect(Collectors.groupingBy(Project::getPrice)).entrySet().stream()
				.filter(entry -> entry.getValue().size() > 1)
				.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
	}

	public Map<Double, List<Project>> sortedProjectsByPrice(List<Project> listOfProducts) {
		return listOfProducts.stream()
				.collect(Collectors.groupingBy(Project::getPrice, TreeMap::new, Collectors.toList()));
	}

	public Optional<Map.Entry<Double, List<Project>>> getPriceWithMostProjects(List<Project> listOfProducts) {
		return listOfProducts.stream().collect(Collectors.groupingBy(Project::getPrice)).entrySet().stream()
				.filter(entry -> entry.getValue().size() > 1)
				.max(Comparator.comparingInt(entry -> entry.getValue().size()));
	}

}
