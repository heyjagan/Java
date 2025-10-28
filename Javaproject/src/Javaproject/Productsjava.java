package Javaproject;

import java.util.List;

public class Productsjava {
	int id;
	String title;
	String description;
	String category;
	double price;
	double discountPercentage;
	double rating;
	int stock;
	List<String> tags;
	String brand;
	String sku;
	double weight;
	Dimensions dimensions;
	String warrantyInformation;
	String shippingInformation;
	String availabilityStatus;
	List<Review> reviews;
	String returnPolicy;
	int minimumOrderQuantity;
	Meta meta;
	List<String> images;
	String thumbnail;

	static class Dimensions {
		double width;
		double height;
		double depth;
	}

	static class Review {
		int rating;
		String comment;
		String date;
		String reviewerName;
		String reviewerEmail;
	}

	static class Meta {
		String createdAt;
		String updatedAt;
		String barcode;
		String qrCode;
	}
}
