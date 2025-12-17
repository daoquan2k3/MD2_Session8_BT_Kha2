package ss8;

import java.util.Scanner;

public class ss8_kha2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập thông tin sách: ");
        System.out.println("Nhập tên sách: ");
        String title = sc.nextLine();
        System.out.println("Nhập tên tác giả: ");
        String author = sc.nextLine();
        System.out.println("Nhập giá sách: ");
        double price = sc.nextDouble();

        Book book = new Book(title, author, price);
        System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", Price: " + book.getPrice());
    }

    public static class Book {
        private String title;
        private String author;
        private double price;
        public Book(String title, String author, double price) {
            this.title = title;
            this.author = author;
        }
        public String getTitle() {
            return title;
        }
        public String getAuthor() {
            return author;
        }
        public double getPrice() {
            return price;
        }
    }
}
