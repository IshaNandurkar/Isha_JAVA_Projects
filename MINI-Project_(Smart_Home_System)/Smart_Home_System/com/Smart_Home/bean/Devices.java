   package com.Smart_Home.bean;

import com.Smart_Home.service.*;

public abstract class Devices implements Controllable , EnergyMonitor {
    private int deviceId;
    private String deviceName;
    private boolean powerStatus;
    private double energyConsumption;  //in watts per hr

    public static int totalDevices = 0;

    protected final String companyName = "SmartTech";

    public Devices(int deviceId, String deviceName, double energyConsumption){
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.energyConsumption = energyConsumption; 
        totalDevices++;
    }

    @Override
    public void turnON(){
        this.powerStatus = true;
    }

    @Override
    public void turnOFF(){
        this.powerStatus = false;
    }

    @Override
    public boolean is_On(){
        return powerStatus;
    }

    @Override
    public double calculateEnergy(double hours){
        return energyConsumption * hours;
    } 

    public abstract void showDeviceInfo();

    // innner class to calculate cost
    public class EnergyCalculator{
        private static final double cost_per_watt = 0.05;
        public void showCost(double hours){
            double cost = calculateEnergy(hours) * cost_per_watt;
            System.out.println("Cost For " + deviceName + "(" + hours +")" + " hrs : " + cost  );
        }
    }

    //Getters
    public int getDeviceId(){ return deviceId;}
    public String getDeviceName(){ return deviceName;}
    public boolean getPowerStatus() { return powerStatus;}
    public double getEnergyCosumption(){ return energyConsumption;}
    @Override
    public String toString(){
        return "Device_Id : "+ deviceId + ", Name : "+ deviceName + ", Status : " + (powerStatus ? "ON" : "OFF");
    }
}
