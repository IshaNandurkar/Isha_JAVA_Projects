package com.Library.Services;

import com.Library.bean.Item;

public class LibraryManager implements LibraryOperation{
    private Item [] libraryCollection;
    private int size;      // number of items currently in the library
    private int capacity;  // maximum capacity of the library

    //constructor
    public LibraryManager(int capacity){
        this.capacity = capacity;
        libraryCollection =new Item[capacity];
        size = 0;
    }
    
    @Override
    public void addNewItem(Item item){
        if(size > capacity){
            System.out.println("Library is Full ! Cannot Add More item.");
            return;
        }
        libraryCollection[size++] = item;
        System.out.println("Item added Successfully : " + item.getTitle());
    }

    @Override
    public void removeItem(int id){
        boolean found = false;
        for(int i =0;i < size; i++){
            if(libraryCollection[i].getID() == id){
                //shift all elements after i to left
                for(int j=i ; j<size-1;j++){
                    libraryCollection[j] = libraryCollection[j+1];
                }
                libraryCollection[size-1] = null ; // remove last duplicate
                size--;
                found = true;
                System.out.println("Item Removed Successfully!");
                break;
            }
        }
        if(!found){
            System.out.println("Item not Found");
        }
    }

    @Override
    public void displayAllItem(){
        if(size==0){
            System.out.println("No Item in the Library.");
            return;
        }
        for(int i=0;i<size; i++){
            libraryCollection[i].print();
        }
    }

    @Override
    public Item searchItem(int id){
        for (int i=0;i<size;i++){
            if(libraryCollection[i].getID()==id){
                return libraryCollection[i];
            }
        }
        return null; // not found
    }

}
