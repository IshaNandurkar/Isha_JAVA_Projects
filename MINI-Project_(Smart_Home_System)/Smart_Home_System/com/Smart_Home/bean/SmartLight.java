package com.Smart_Home.bean;

public class SmartLight extends Devices{
    private int brightness;
    
    public SmartLight(int deviceId, String deviceName, double energyConsumption, int brightness){
        super(deviceId,deviceName,energyConsumption);
        this.brightness = brightness;
    }

    @Override
    public void showDeviceInfo(){
        System.out.println("Smart Light [" + getDeviceName() + "] - Brightness : " + brightness + "% , Status : " + (is_On() ? "ON" : "OFF"));
    }
    
    // overload method 
    public double calculateEnergy(int hours, int brightness){
        return super.calculateEnergy(hours) * (brightness/100.0);
    }

    public int getBrightness(){
        return brightness;
    }
}
