package com.Library.app;

import com.Library.bean.*;
import com.Library.Services.*;
import java.util.*;

public class LibraryApp {
    public static void main(String [] args){
        Scanner sc  = new Scanner(System.in);
        LibraryManager manager = new LibraryManager(100); // max 100 items

        //sample items
        Item b1 = new Book(101,"java Programming",3,"Pooja kale");
        Item j1 = new JournalPaper(102,"AL Rersearch", 2, "Dr. Patil", 2020);
        Item v1 = new Video(103, "Inception", 5, 148, "Christoper Nolan", "Sci-fri", 2011);
        Item c1 = new CD(104,"Marathi Hits",4,60,"Ajay-Atul","Music");

        // Adding sample Items
        manager.addNewItem(b1);
        manager.addNewItem(j1);
        manager.addNewItem(v1);
        manager.addNewItem(c1);

        int choice;
        do{
            System.out.println("/n --------Library Menu----------");
            System.out.println("1. Display All Items");
            System.out.println("2. Search item by Id");
            System.out.println("3. Add New Items");
            System.out.println("4. Remove Item by Id");
            System.out.println("5. Check Out Item");
            System.out.println("6. Check In Items");
            System.out.println("7. Exit");

            System.out.print("Enter your choice :");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    manager.displayAllItem();
                    break;

                case 2:
                    System.out.print("Enter Item ID to Search:");
                    int searchId = sc.nextInt();
                    Item found = manager.searchItem(searchId);
                    if(found!=null) found.print();
                    else System.out.println("Item not Found!!");
                    break;

                case 3:
                    System.out.print("Select Item Type : 1.Book , 2.JournelPaper, 3.Video, 4.CD :-");
                    int type = sc.nextInt();
                    System.out.print("Enter Id : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title : ");
                    String title = sc.nextLine();

                    System.out.print("Enter number of Copies : ");
                    int copies = sc.nextInt();
                    sc.nextLine();

                    Item newItem = null;

                    switch (type) {
                        case 1:
                            System.out.print("Enter Author : ");
                            String author = sc.nextLine();
                            newItem = new Book(id, title, copies, author);
                            break;

                        case 2:
                            System.out.print("Enter Author: ");
                            String jAuthor = sc.nextLine();
                            System.out.print("Enter Year Published : ");
                            int year = sc.nextInt();
                            newItem = new JournalPaper(id, title, copies, jAuthor, year);
                            break;
                        
                        case 3:
                            System.out.print("Enter Runtime(Minutes) :");
                            int runtime = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Director: ");
                            String director = sc.nextLine();

                            System.out.print("Enter Genre : ");
                            String genre = sc.nextLine();

                            System.out.print("Enter Year Published : ");
                            int yrReleased = sc.nextInt();

                            newItem = new Video(id, title, copies, runtime, director, genre, yrReleased);
                            break;

                        case 4:
                            System.out.print("Enter Runtime(minutes) : ");
                            int cdRuntime = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Artist : ");
                            String artist = sc.nextLine();

                            System.out.print("Enter Genre :");
                            String cdGenre = sc.nextLine();

                            newItem = new CD(id, title, copies, cdRuntime, artist, cdGenre);
                            break;
                        default:
                            System.out.println("Invalid type!!");
                            break;
                    }
                    if(newItem !=null) manager.addNewItem(newItem);
                    break;
                case 4:
                    System.out.print("Enter Item ID to remove : ");
                    int removeId = sc.nextInt();
                    manager.removeItem(removeId);
                    break;

                case 5:
                    System.out.print("Enter Item ID to Check Out: ");
                    int checkoutId = sc.nextInt();
                    Item toCheckout = manager.searchItem(checkoutId);
                    if (toCheckout != null) toCheckout.checkOut();
                    else System.out.println("Item not found!!");
                    break;
                    
                case 6:
                    System.out.print("Enter Item Id to Check In :");
                    int checkinId = sc.nextInt();
                    Item toCheckin = manager.searchItem(checkinId);
                    if(toCheckin != null) toCheckin.checkIn();
                    else System.out.println("Item not found!");
                    break;
                
                case 0:
                    System.out.println("Exiting.....");
                    break;
                default: System.out.println("Invalid Choice!!");
                    break;
            }

        }while(choice !=0);

        sc.close();

    }
    
}
