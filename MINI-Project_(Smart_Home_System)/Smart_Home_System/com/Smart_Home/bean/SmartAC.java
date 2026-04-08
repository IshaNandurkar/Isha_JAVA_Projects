package com.Smart_Home.bean;

public class SmartAC extends Devices {
    private int temperature;

    public SmartAC(int id, String name, double energy, int temp){
        super(id, name, energy);
        this.temperature = temp;
    }

    @Override
    public void showDeviceInfo(){
        System.out.println("Smart AC [" + getDeviceName() + "] - Temperature : " + temperature + "C , Status : " + (is_On() ? "ON" : "OFF"));
    }
}
