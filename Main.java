package com.test3;

public class Main{
    public static void main(String[] args){

        Library library = new Library();
        Book b1 = new Book("ISBN123","Java Basics",true);
        Book b2 = new Book("ISBN456","Data Structures",false);

        library.addBook(b1);
        library.addBook(b2);

        System.out.println("Available Books: " +library.getTotalBooksCount());
        try{
            library.borrowBook("ISBN123");
            System.out.println("Available Books: "+ library.getTotalBooksCount());

            library.borrowBook("ISBN456");

        }catch(BookNotFoundException e){
            System.out.println(e.getMessage());
        }catch(IllegalStateException e){
            System.out.println(e.getMessage());
        }
        try{
            library.borrowBook("ISBN999");

        }catch(BookNotFoundException e){
            System.out.println(e.getMessage());
        }
    }
}

