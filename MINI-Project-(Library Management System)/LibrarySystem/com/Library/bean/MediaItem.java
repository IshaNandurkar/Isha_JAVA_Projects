package com.Library.bean;

public abstract class MediaItem extends Item{
    private int runtime; // int min

    public MediaItem(int id, String title, int numCopies, int runtime){
        super(id, title, numCopies);
        this.runtime = runtime;
    }

    public int getRunTime(){ return runtime;}
    public void setRuntime(int runtime){ this.runtime = runtime;}

    @Override
    public String toString(){
        return super.toString() + "| Runtime: " +  runtime + "Minutes";
    }
}
