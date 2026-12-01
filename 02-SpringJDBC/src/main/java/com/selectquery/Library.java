package com.selectquery;

public class Library {
    private int bookId;
    private String name;
    private double price;


    public Library() {
    }

//    public Library(int bookId, String name, double price) {
//        this.bookId = bookId;
//        this.name = name;
//        this.price = price;
//    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

//    public int getBookId() {
//        return bookId;
//    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

//    public double getPrice() {
//        return price;
//    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Library{" +
                "bookId=" + bookId +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
