package Main;


import entities.Order;
import entities.OrderItem;
import entities.Product;
import enums.OrderStatus;

import javax.swing.text.DateFormatter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        LocalDate d01 = LocalDate.now();
        OrderItem orderItem = new OrderItem();
        Order order = new Order();
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Birth date (DD/MM/YYYY): ");
        String birthDay = sc.next();
        System.out.println("Enter the order data");
        System.out.print("Status: ");
        String orderStatus = sc.next();
        System.out.print("How many items to this order? ");
        int n = sc.nextInt();
        List<OrderItem> listProduto = new ArrayList<>();
        List<Product> listNome = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.println("Enter " + i + " item data");
            System.out.print("Product name: ");
            String nomeProduto = sc.next();
            System.out.print("Product price: ");
            Double price = sc.nextDouble();
            System.out.print("Quantity: ");
            Integer quantity = sc.nextInt();
            orderItem = new OrderItem(quantity, price);
            Product product = new Product(nomeProduto);
            listProduto.add(orderItem);
            listNome.add(product);
        }
        System.out.print("Order moment: " + d01.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println();
        System.out.print("Order status: " + orderStatus);
        System.out.println();
        System.out.print("Client: " + name + " " +  birthDay + " - " + email);
        System.out.println();
        System.out.println("Order itens");
        for (int i = 0; i < n; i++) {
            int quantity = listProduto.get(i).getQuantity();
            Double price = listProduto.get(i).getPrice();
            String nomeProduto = listNome.get(i).getName();
            Double subTotal = listProduto.get(i).subTotal();
            System.out.println(orderItem.toString(nomeProduto, quantity, price, subTotal));
        }
        System.out.println("Total price: ");
        System.out.println(order.total());

    }
}