/**
 * Assignment 2: Library System
 * Name: Linh Le
 * Date: 7/2/25
**/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class librarySystem {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        boolean program = true;
        ArrayList<String> titles = new ArrayList<>(List.of("night circus", "harry potter", "atomic habits", "persuasion"));
        ArrayList<String> authors = new ArrayList<>(List.of(" erin morgenstern", "jk rowling", "james clear", "jane austin"));
        ArrayList<Integer> quantities = new ArrayList<>(List.of(10, 8, 10, 8));


        while(program){
            System.out.println();
            System.out.println("Welcome to the library...");
            System.out.println("Select an option: \n A. Add Books \n B. Borrow Book \n C. Return Book \n Q. Exit");
            String input = console.nextLine().toUpperCase();

            switch(input){
                case "A":
                    addBook(titles, authors, quantities, console);
                    break;
                case "B":
                    borrowBook(titles, authors, quantities, console);
                    break;
                case "C":
                    returnBook(titles, authors, quantities, console);
                    break;
                case "Q": // "Q" to end program
                    System.out.println("See you next time!");
                    program = false;
                    break;
            }

        // view library current selection and quantity of books 
        System.out.println();
        System.out.println("------------Current library------------");
        System.out.println("titles: " + titles);
        System.out.println("authors: " + authors);
        System.out.println("quantities: " + quantities);
        }
        console.close();
       


    }

// addBook method: add more copies of existing book or add new book library 
public static void addBook(ArrayList<String> titles, ArrayList<String> authors, ArrayList<Integer> quantities, Scanner console){
    System.out.println("Enter book title: ");
    String bookTitle = console.nextLine().toLowerCase();

    System.out.println("Enter author: ");
    String author = console.nextLine().toLowerCase();

    System.out.println("Enter quantity: ");
    int addQuantity = console.nextInt();
    console.nextLine();

    // adding more of a book already in library 
    if(titles.contains(bookTitle)){
        int index = titles.indexOf(bookTitle);
        int bookQuant = quantities.get(index);
        quantities.set(index, bookQuant + addQuantity);
        System.out.println("\n Sucessfully added book!");

    }else{ // adding NEW book to library 
        System.out.println("Adding a new book to the library! ");
        titles.add(bookTitle);
        authors.add(author);
        quantities.add(addQuantity);

        System.out.println("\n Successfully added new book!");
    }
}

// borrowBook method: borrow appropriate number of book that exists in library 
public static void borrowBook(ArrayList<String> titles, ArrayList<String> authors, ArrayList<Integer> quantities, Scanner console){
    System.out.println("Enter book title: ");
    String bookTitle = console.nextLine().toLowerCase();

    System.out.println("Enter quantity to borrow: ");
    int borrowQuantity = console.nextInt();
    console.nextLine();

    int index = titles.indexOf(bookTitle);       

        // Check if book exists and if enough copies to borrow 
        if(titles.contains(bookTitle) && quantities.get(index) >= borrowQuantity){
        quantities.set(titles.indexOf(bookTitle), quantities.get(index) - borrowQuantity);
        System.out.println("Sucess!");

        }else{
            System.out.println("\n Error! Book not in library or not enough copies to borrow!");
        }
    
    
}

// returnBook method: return copies of book that exists in library 
public static void returnBook(ArrayList<String> titles, ArrayList<String> authors, ArrayList<Integer> quantities, Scanner console){
    System.out.println("Enter book title: ");
    String bookTitle = console.nextLine().toLowerCase();

    System.out.println("Enter quantity to return: ");
    int returnQuantity = console.nextInt();
    console.nextLine();

    int index = titles.indexOf(bookTitle);    

    // Check if book exists and adds returned books to quantity 
    if(titles.contains(bookTitle)){
        quantities.set(index, quantities.get(index) + returnQuantity);
        System.out.println("Sucessfully returned!");
    }else{
        System.out.println("\n Error! That Book does not belong to this library!");
    }
}
}

