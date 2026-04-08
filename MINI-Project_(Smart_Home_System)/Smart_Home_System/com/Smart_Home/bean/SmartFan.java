package com.Smart_Home.bean;

public class SmartFan extends Devices{
    private int speedLevel;

    public SmartFan(int deviceId, String deviceName, double energyConsumption, int speedLevel){
        super(deviceId, deviceName, energyConsumption);
        this.speedLevel = speedLevel;
    }


    @Override
    public void showDeviceInfo(){
        System.out.println("Smart Fan [" + getDeviceName() + "] - Speed : " + speedLevel + ", Status : " + (is_On() ? "ON" : "OFF"));
    }

 
    public int getSpeedLevel(){
        return speedLevel;
    }
}
