package com.Smart_Home.service;

import com.Smart_Home.bean.*;
import java.util.*;
import java.util.stream.*;

public class DeviceServiceimple extends DeviceService {
    @Override
    public void addDevice(Devices d){
        devices.add(d);
        System.out.println("Device Added");
        d.getDeviceName();
    }

    @Override
    public void displayDevices(){
        if(devices.isEmpty()){
            System.out.println("No Devices Avaliable.");
            return;
        }
        System.out.println("/n ============= Devices List ===================");
        for(Devices d : devices){
            d.showDeviceInfo();

            //polymorphic behaviour and instanceof demo
            if(d instanceof SmartLight) {
                SmartLight s1 = (SmartLight) d;
                 System.out.println("Adjusted Energy (5hrs) : "+ s1.calculateEnergy(5, s1.getBrightness())+ "watts");
            }
            else{
                System.out.println("Estimated Energy (5hrs ) : "+ d.calculateEnergy(5) + " watts");
            }

            Devices.EnergyCalculator cal = d.new EnergyCalculator();
            cal.showCost(5);
            System.out.println("------------------------------------------------");
        }      
    }

    @Override
    public void turnDeviceON(int id){
        for (Devices d : devices){
            if(d.getDeviceId() == id){
                d.turnON();
                System.out.println(d.getDeviceName() + "turned ON");
                return;
            }
        }
        System.out.println("Device not found!!");
    }

    @Override
    public void turnDeviceOFF(int id){
        for (Devices d : devices){
            if(d.getDeviceId() == id){
                d.turnOFF();
                System.out.println(d.getDeviceName() + "turned OFF");
                return;
            }
        }
        System.out.println("Device not found!!");
    }

    @Override
    public int getTotalDevice(){
        return Devices.totalDevices;
    }

    // sorting devices alphabetically
    @Override
    public void sortDeviceByName(){
        devices.sort(Comparator.comparing(Devices::getDeviceName));
        System.out.println("Devices Sorted Alphabetically.");
    }

    //Searching device  name (case - in sensitive)
    @Override
    public void searchDeviceByName(String name){
        List<Devices> result = devices.stream()
                .filter(d-> d.getDeviceName().equalsIgnoreCase(name))
                .collect(Collectors.toList());
        
        if(result.isEmpty()){
            System.out.println("No Devices Found with name : " + name);
        } else {
            System.out.println("Search result : ");
            result.forEach(Devices::showDeviceInfo);
        }
    }

}
