//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
package com.java.oop;

import java.sql.SQLOutput;
import java.time.LocalDate;

public class Main{
    public static void main(String[] args){
        int price;
        price = 100;
        Product product;
        product = new Product();
        product.id = 1;
        product.name = "Apple iPhone 17 Pro 256 GB";
        product.maxRetailPrice = 134000;
        product.rating = 4.4f;
        product.reviewsCount = 333;
        product.noOfPurchases = 555;
        product.discountPercentage = 5;
        product.isAvailable = false;
        product.company = "Apple";
        product.category = "Electronics";
        System.out.println("Id : " + " " + product.id);
        System.out.println("Name: " + " " + product.name);
        System.out.println("MaxRetailPrice: " + " " + product.maxRetailPrice);
        System.out.println("Rating: " +  " " + product.rating);
        System.out.println("ReviewsCount: " +  "  " + product.reviewsCount);
        System.out.println("noOfPurchases: " + " " + product.noOfPurchases);
        System.out.println("Discount Percentage: " + " " + product.discountPercentage);
        System.out.println("Is Available: " + " " + true);
        System.out.println("Company: " + " " + product.company);
        System.out.println("Category: " + " " + product.category);

        Product product1 = new Product();
        //product1 = new Product();
        product1.id = 5;
        product1.name = "Godrej 1.5 Ton 3 Star, 5 Years Comprehensive Warranty, AI Powered, 5-In-1 Convertible Cooling, Inverter Split AC";
        product1.maxRetailPrice = 34000;
        product1.rating = 3.8f;
        product1.reviewsCount = 314;
        product1.noOfPurchases = 100;
        product1.discountPercentage = 31;
        product1.isAvailable = true;
        product1.company = "Godrej";
        product1.category = "Electrical Appliances";
        System.out.println("Id : " + " " + product1.id);
        System.out.println("Name: " + " " + product1.name);
        System.out.println("MaxRetailPrice: " + " " + product1.maxRetailPrice);
        System.out.println("Rating: " +  " " + product1.rating);
        System.out.println("ReviewsCount: " +  "  " + product1.reviewsCount);
        System.out.println("noOfPurchases: " + " " + product1.noOfPurchases);
        System.out.println("Discount Percentage: " + " " + product1.discountPercentage);
        System.out.println("Is Available: " + " " + true);
        System.out.println("Company: " + " " + product1.company);
        System.out.println("Category: " + " " + product1.category);

        Customer customer;
        customer = new Customer();
        customer.id = 36;
        customer.name = "Yamini";
        customer.age = 20;
        customer.gender = "female";
        customer.mobileNo = 1234567890;
        customer.email = "yaminimallekedi@gmail.com";
        customer.address = "H.no.14-73, HAL Colony, Shapur Nagar, 5000555";
        customer.dateOfBirth = "28-07-2004";
        customer.userName = "yamini";
        customer.password = "yamini@28";
        customer.profilePreference = "Fashion, Electronics";
        customer.paymentMethod = "UPI";

        System.out.println("ID: " + customer.id);
        System.out.println("Name: " + customer.name);
        System.out.println("Age: " + customer.age);
        System.out.println("DOB" + customer.dateOfBirth);
        System.out.println("Gender: " + customer.gender);
        System.out.println("Mobile: " + customer.mobileNo);
        System.out.println("Email: "+ customer.email);
        System.out.println("Address: " + customer.address);
        System.out.println("Account Details");
        System.out.println("UserName: " + customer.userName);
        System.out.println("Password: " + customer.password);
        System.out.println("ProfilePreference: " + customer.profilePreference);
        System.out.println("PaymentMEthod: " + customer.paymentMethod);















    }
}