
package com.LogicalStatements;

import java.util.Scanner;

public class MarketPOC {

	public static void main(String[] args) {

		System.out.println("SUPER MARKET");

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Category of List:");
		String catg = sc.next();
		String yn = "";

		do {
			switch (catg) {

			case "fruits" -> {

				int all_fruit_total = 0;
				String fyn = "";

				do {

					System.out.println("Enter the Fruit:");
					String fruit = sc.next();

					switch (fruit) {

					case "orng" -> {
						System.out.println("Orange 1kg = 100rs");
						all_fruit_total += 100;
					}

					case "mng" -> {
						System.out.println("Mango 1kg = 120rs");
						all_fruit_total += 120;
					}

					case "apple" -> {
						System.out.println("Apple 1kg = 150rs");
						all_fruit_total += 150;
					}

					case "bnana" -> {
						System.out.println("Banana 1kg = 50rs");
						all_fruit_total += 50;
					}

					default -> {
						System.out.println("Fruit not available");
					}
					}

					System.out.println("Do you want more fruits? Press f to continue or n to stop:");
					fyn = sc.next();

				} while (fyn.equalsIgnoreCase("y"));

				System.out.println("Total Fruit Bill: " + all_fruit_total);
			}

			case "Vegitables" -> {
				String vyn = "";
			do{
				System.out.println("Enter veg item");
				String veg_item = sc.next();
				double veg_price = 0;

				switch (veg_item) {

				case "tmt" -> {
					System.out.println("Tomato per kg is 50 rs");
					double tmt_price = 50.0;
					veg_price += tmt_price;
				}

				case "ptt" -> {
					System.out.println("Potato per kg is 40 rs");
					double ptt_price = 40.0;
					veg_price += ptt_price;
				}

				case "onion" -> {
					System.out.println("Onion per kg is 60 rs");
					double onion_price = 60.0;
					veg_price += onion_price;
				}

				case "carrot" -> {
					System.out.println("Carrot per kg is 70 rs");
					double carrot_price = 70.0;
					veg_price += carrot_price;
				}

				case "brinjal" -> {
					System.out.println("Brinjal per kg is 45 rs");
					double brinjal_price = 45.0;
					veg_price += brinjal_price;
				}

				case "cabbage" -> {
					System.out.println("Cabbage per kg is 35 rs");
					double cabbage_price = 35.0;
					veg_price += cabbage_price;
				}

				case "beans" -> {
					System.out.println("Beans per kg is 80 rs");
					double beans_price = 80.0;
					veg_price += beans_price;
				}

				case "chilli" -> {
					System.out.println("Chilli per kg is 90 rs");
					double chilli_price = 90.0;
					veg_price += chilli_price;
				}

				case "cucumber" -> {
					System.out.println("Cucumber per kg is 30 rs");
					double cucumber_price = 30.0;
					veg_price += cucumber_price;
				}

				case "spinach" -> {
					System.out.println("Spinach per kg is 25 rs");
					double spinach_price = 25.0;
					veg_price += spinach_price;
				}
				default -> System.out.println("Entered veg is not available");

				}
				System.out.println("Do you want enter veg again..? click y for yes n for no");
				vyn = sc.next();
			}while(vyn.equalsIgnoreCase("y"));
			}
			default -> System.out.println("Given Category is Not in the List!");
			}
			System.out.println("Do you want to continue with Category..? Click y for yes N for no");
			yn = sc.next();
		} while (yn.equalsIgnoreCase("y"));

	}
}
