package controller;

import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class BroadCaster {

    ArrayList<DataOutputStream> dataOutputStreams=new ArrayList<DataOutputStream>();
    ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);
    Random random=new Random();

    public synchronized void addDataOutputStream(DataOutputStream dos){
        dataOutputStreams.add(dos);
    }

    BroadCaster(){
        startBroadCaster();
    }
    int counter=0;
    public synchronized void startBroadCaster(){
        scheduledExecutorService.scheduleAtFixedRate(() -> {
            List<DataOutputStream> disconnected = new ArrayList<>();

            String weatherData=generateRandomData();

            synchronized (dataOutputStreams) {
                for (DataOutputStream dos : dataOutputStreams) {
                    try {
                        dos.writeUTF(weatherData);
                        dos.flush();
                    } catch (IOException e) {
                        System.out.println("Client disconnected, removing stream...");
                        disconnected.add(dos);
                        try { dos.close(); } catch (IOException ignored) {}
                    }
                }


                dataOutputStreams.removeAll(disconnected);
            }

            System.out.println("Broadcasted value: " + counter);
            counter++;

        }, 0, 10, TimeUnit.SECONDS);
    }

    public String generateRandomData() {

        int temp = 15 + random.nextInt(21);        // 15°C to 35°C
        int humidity = 30 + random.nextInt(61);    // 30% to 90%
        int windSpeed = random.nextInt(61);        // 0 km/h to 60 km/h

        return temp + " C | " + humidity + "% | " + windSpeed + " km/h";
    }

    };





