package com.shop_app;

import java.util.Arrays;
import io.helidon.webserver.Routing;
import io.helidon.webserver.ServerConfiguration;
import io.helidon.webserver.WebServer;
import java.net.InetAddress;
import java.net.UnknownHostException;
//import java.util.logging.Level;
//import java.util.logging.Logger;

public class Main {
    public static void main(String[] args) throws Exception {
        final String SHARPS = "#######################################";

        print(SHARPS);

        Customer c1 = new Customer("Pinky", 3);

        print("Hello, " + c1.getName());

        print(SHARPS);

        print("Minimum price value: " + Clothing.MIN_PRICE);

        Clothing item1 = new Clothing("Blue Jacket"     , 20.9);
        Clothing item2 = new Clothing("Orange T-Shirt"  , 10.5  , "S");
        Clothing item3 = new Clothing("Green Scarf"     , 5     , "S");
        Clothing item4 = new Clothing("Blue T-Shirt"    , 10.5  , "S");

        Clothing[] items = {item1, item2, item3, item4};

        try {
            Itemlist list = new Itemlist(items);

            Routing routing = Routing.builder().get("/items", list).build();

            ServerConfiguration config = ServerConfiguration.builder().bindAddress(InetAddress.getLocalHost()).port(8888).build();

            WebServer ws = WebServer.create(config, routing);

            ws.start();
        } catch (UnknownHostException ex) {
            ex.printStackTrace();
        }

        print(SHARPS);

        print("ShopApp.Customer has choose 1xItem1 and 2xItem2");

        print(SHARPS);

        print(c1.getName() + "'s size is '" + c1.getSize() + "'.");

        print(SHARPS);

        c1.addItems(items);

        for (Clothing item : c1.getItems()) {
            System.out.println(item);
        }

        print("Must pay: $" + c1.getTotalClothingCost());

        print(SHARPS);

        double averagePrice = c1.getTotalClothingCost() / c1.getItems().length;

        print("Total average price: " + averagePrice);

        print(SHARPS);

        int     count           = 0;
        double  totalPriceSizeL = 0;

        for (Clothing item: c1.getItems()) {
            if (item.getSize().equals("L")) {
                totalPriceSizeL += item.getPrice();
                count++;
            }
        }

        double averagePriceSizeL;

        try {
            if (count == 0) throw new ArithmeticException("No se puede dividir por cero. Variable 'count'. Línea 61.");

            averagePriceSizeL = totalPriceSizeL / count;

            if (Double.isNaN(averagePriceSizeL)) throw new ArithmeticException("Es una división por cero entre doubles");
        } catch (ArithmeticException e) {
            averagePriceSizeL = 0;
            print("Arithmetic Exception: " + e.getMessage());
        } catch (Exception e) {
            averagePriceSizeL = 0;
            print("Exception: " + e.getMessage());
        }

        print("Total L size average price : " + averagePriceSizeL);

        print(SHARPS);

        if (count > 0) print("Count tiene valor, recién acá haría las cuentas para evitar la execption");
        if (count < 0) print("Acá tendría una exception para manejar");

        print(SHARPS);

        Arrays.sort(c1.getItems());

        for (Clothing item: c1.getItems()) {
            System.out.println(item);
        }
    }

    public static void print (String msg) {
        System.out.println(msg);
    }
}