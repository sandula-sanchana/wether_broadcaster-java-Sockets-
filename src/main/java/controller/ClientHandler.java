package controller;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class ClientHandler implements Runnable{
    Socket localSocket;
    BroadCaster broad;
    DataOutputStream dataOutputStream;

    ClientHandler(Socket localSocket,BroadCaster broad){
        this.localSocket=localSocket;
        this.broad=broad;
    }
    @Override
    public void run() {
        try {
            dataOutputStream=new DataOutputStream(localSocket.getOutputStream());
            broad.addDataOutputStream(dataOutputStream);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
