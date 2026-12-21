package org.example;

public class Product {
    String name;
    String dateOfManufacture;
    String manufacturer;
    String countryOfOrigin;
    int price;
    boolean isReserved;

    public Product(String name, String dateOfManufacture, String manufacturer, String countryOfOrigin, int price, boolean isReserved){
        this.name = name;
        this.dateOfManufacture = dateOfManufacture;
        this.manufacturer = manufacturer;
        this.countryOfOrigin = countryOfOrigin;
        this.price = price;
        this.isReserved = isReserved;
    }

    public static void main(String[] args){
        Product product1 = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Electronics", "Корея", 5599, true);
        product1.info();
        arrProduct();
    }
    public void info(){
        System.out.println("Имя: " + this.name + "; Дата производства: " + this.dateOfManufacture + "; Производитель: " + this.manufacturer + "; Страна: " + this.countryOfOrigin + "; Цена: " + this.price + "; Статус бронирования: " + this.isReserved);
    }
    public static void arrProduct(){
        System.out.println(" ");

        Product[] productsArrays = new Product[5];
        productsArrays[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Electronics", "Корея", 5599, true);
        productsArrays[1] = new Product("MacBook Air 13 M3", "15.10.2024", "Apple Inc", "Китай", 1199, false);
        productsArrays[2] = new Product("PlayStation 5 Slim", "20.08.2024", "Sony Interactive Entertainment", "Япония", 499, true);
        productsArrays[3] = new Product("Кофемашина De'Longhi Magnifica S", "12.05.2025", "De'Longhi", "Италия", 450, false);
        productsArrays[4] = new Product("Беспроводные наушники WH-1000XM5", "03.11.2024", "Sony", "Малайзия", 349, false);

        for (Product productsArray : productsArrays) {
            productsArray.info();
        }
    }

}