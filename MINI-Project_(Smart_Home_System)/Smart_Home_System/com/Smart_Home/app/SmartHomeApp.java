package com.Smart_Home.app;
import com.Smart_Home.bean.*;
import com.Smart_Home.service.*;

import java.text.BreakIterator;
import java.util.*;

public class SmartHomeApp {
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        DeviceServiceimple service = new DeviceServiceimple();
        
        //preloaded devices
        service.addDevice(new SmartLight(101,"BedRoom Light",12,80));
        service.addDevice(new SmartFan(102,"Celling",40,3));
        service.addDevice(new SmartAC(103,"Living Room AC",1500,24));

        while(true){
            System.out.println("-----------------------SMART HOME SYSTEM---------------------------");
            System.out.println("1. Add Devices.");
            System.out.println("2. Display Devices");
            System.out.println("3. Turn Device ON");
            System.out.println("4. Turn device OFF");
            System.out.println("5. Sort Device By Name");
            System.out.println("6. Search Device By Name.");
            System.out.println("7. Show Total Devices.");
            System.out.println("8. Exit.");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enetr id, name, Energy : ");
                    int id = sc.nextInt();
                    String name  = sc.nextLine();
                    double energy = sc.nextDouble();
                    
                    System.out.print("Select Type : 1. Light / 2. Fan / 3. AC");
                    int type = sc.nextInt();
                    if(type==1){
                        service.addDevice(new SmartLight(id, name, energy, 70));
                    }
                    else{
                        if(type==2){
                            service.addDevice(new SmartFan(id, name, energy, type));
                        }
                        else{
                            if(type==3){
                                service.addDevice(new SmartAC(id, name, energy, 24));
                            }
                            else{
                                System.out.println("Invalid Type!!");
                            }
                        }
                    }
                    break;
                case 2 : service.displayDevices();
                    break;

                case 3: System.out.print("Enter id to turnON : ");
                    service.turnDeviceON(sc.nextInt());
                    break;
                case 4 : System.out.print("Enter id to turnOFF : ");
                    service.turnDeviceOFF(sc.nextInt());
                    break;
                case 5: service.sortDeviceByName();
                    break;
                case 6: System.out.print( " Enter Device Name to Search : ");
                        service.searchDeviceByName(sc.nextLine());
                        break;
                case 7:
                        System.out.println("Total Devices : " + service.getTotalDevice());
                        break;
                case 8 : System.out.println("Exiting.....GoodBye");
                        System.exit(0);
        
                default:
                    System.out.println("invalid Choice !!");
                    break;
            }

        }

    }
    
}
