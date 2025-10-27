package controller;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;

public class Server {
    static ServerSocket serverSocket;
    static Socket localSocket;
    static ArrayList<ClientHandler> clients=new ArrayList<>();

    public static void main(String[] args) {
        try {
            serverSocket=new ServerSocket(2003);
            System.out.println("server started");
            BroadCaster broad=new BroadCaster();
            while(true){
                localSocket=serverSocket.accept();
                System.out.println("client connected");
                ClientHandler client=new ClientHandler(localSocket,broad);
                new Thread(client).start();
                clients.add(client);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
