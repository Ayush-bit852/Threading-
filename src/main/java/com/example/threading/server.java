package com.example.threading;

import ch.qos.logback.classic.net.SocketReceiver;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;

public class server {

    public void run() throws IOException {

        int port = 8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(10000);
        while(true){
            System.out.println("Server is Listening " + port);
            Socket acceptedConnection = socket.accept();
            System.out.println("Connection excepted from client "+ acceptedConnection.getRemoteSocketAddress());
            PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream());
        }
    }


    public static void main(String[] args) {

    }
}
