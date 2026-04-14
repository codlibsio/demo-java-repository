package io.codlibs;

import java.io.*;

public class PaymentService {

    public void processPayment(String filePath) {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("FAIL")) {
                    throw new RuntimeException("Payment failed");
                }
            }
        } catch (Exception e) {
            System.out.println("Error");
        }
    }
}