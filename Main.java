package org.example;

import javax.management.MBeanRegistration;
import java.io.*;
import java.rmi.registry.Registry;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException{
        List<RegistrationRecord> records = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("src/main/java/org/example/data.csv"))) {
            String Line;
            while((Line = br.readLine()) != null) {
                String[] values = Line.split(",");
                records.add(new RegistrationRecord(values[0], values[1], values[2], values[3]));
            }
        }

        records.forEach(registrationRecord -> {
            System.out.println(registrationRecord.printRegistrationRecord());
        });

        RegistrationRecord registrationRecord1 = new RegistrationRecord("Jim", "Jim", "Jim", "Jim");
        RegistrationRecord registrationRecord2 = new RegistrationRecord("Bob", "Bob", "Bob", "Bob");
        records.add(registrationRecord1);
        records.add(registrationRecord2);

        records.forEach(registrationRecord -> {
            System.out.println(registrationRecord.printRegistrationRecord());
        });

        System.out.println("List Size: " + records.size());
        System.out.println(records.get(0).printRegistrationRecord());
    }
}