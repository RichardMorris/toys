package concurent;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class MySocketClient {

  public MySocketClient(String host, int port) {
    try (Socket clientSocket = new Socket(host, port)) {
        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

        out.println("Hello, world!");
        out.println("Nice meeting you, goodbye");
        // Signal the server to stop
            out.println("END");
            // Read the server response and printing them out
            // the forEach method uses a completely a different type of Stream from the util.stream package)
        in.lines().forEach(System.out::println);
    } catch (UnknownHostException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
  
  // TODO Auto-generated
  public static void main(String[] args) {
    new MySocketClient("localhost", 1234);
  }

}
