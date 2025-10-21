package concurent;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class MySocketServer {

  public MySocketServer(int port) {
    // create the server socket
    try (ServerSocket serverSocket = new ServerSocket(1234)) {
      System.out.println("Server listening on port "+port);
      // wait for a client to connect
        Socket clientSocket = serverSocket.accept();
        System.out.println("Client connected from "+clientSocket.getInetAddress());
        
        // create the input/output streams
        OutputStreamWriter outWriter = new OutputStreamWriter(clientSocket.getOutputStream());
        PrintWriter sockOut = new PrintWriter(outWriter);  
        InputStreamReader inStream = new InputStreamReader(clientSocket.getInputStream());
        BufferedReader sockIn = new BufferedReader(inStream);

      // Read each line from the client and send back the reversed string
      String line;
      while ((line = sockIn.readLine()) != null) {
        // Test for "END" command to signal 
        if(line.equals("END")) break;
        System.out.println("Server received: "+line);
        // reverse the string
        String reversed = new StringBuilder(line.strip()).reverse().toString();
        // send the reversed string back to the client
        sockOut.println(reversed);
      }
      // close the streams
      sockOut.close();
      sockIn.close();
        
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public static void main(String[] args) {
    new MySocketServer(1234);  
  }

}
