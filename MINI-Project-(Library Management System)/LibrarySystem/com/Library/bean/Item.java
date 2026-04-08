package com.Library.bean;

public abstract class Item {  //direct object cannot be creates (indirectly)
    private int id;
    private String title;
    private int numCopies;

    // constructor
    public Item(){ }
    public Item(int id,String title,int num){

        this.id  = id;
        this.title = title;
        this.numCopies = num;
    }

    //getter-Setters
    public int getID(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }

    public int getnumCopies(){
        return numCopies;
    }
    public void setnumCopies(int numCopies){
        this.numCopies = numCopies;
    }

    public void checkIn(){
        numCopies++;
        System.out.println("Checked in Successfully. Total Copies : " + numCopies);
    }
    public void checkOut(){
        if (numCopies>0){
            numCopies--;
            System.out.println("Checked out Succesfully . Remaining Copies : " + numCopies);
        }else{
            System.out.println("No copies Avaliable for Checkout!!");
        }
    }
    public void addIteam(int num){
        numCopies+=num;
        System.out.println(num + " Copies Added .Total Copies : "+ numCopies);
    }

    @Override                   // try using instanceof for this logic
    public boolean equals(Object obj){
        if (this==obj){
            return true;
        }
        if(obj==null || getClass() != obj.getClass()){
            return false;
        }
        Item item = (Item)obj;
        return id ==item.id;
    }

    // uses get class methods(strict equality only object of same object type) compare equare and a
    // alternative whold be instanceof for loss equality.

    @Override
    public String toString(){
        return "Id :" + id + "| Title : "+ title + "| Copies : "+ numCopies;
    }

    // abstract method
    public abstract void print();
}
