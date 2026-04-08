package com.Smart_Home.service;

import com.Smart_Home.bean.*;
import java.util.*;

public abstract class DeviceService {
    protected List<Devices> devices  = new ArrayList<>();
    
    public abstract void addDevice(Devices d);
    public abstract void displayDevices();
    public abstract void turnDeviceON(int id);
    public abstract void turnDeviceOFF(int id);
    public abstract int getTotalDevice();

    //new advance features
    public abstract void sortDeviceByName();
    public abstract void searchDeviceByName(String name);
    
    
}
