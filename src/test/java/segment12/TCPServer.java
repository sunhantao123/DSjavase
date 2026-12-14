package segment12;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class TCPServer {
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket=new ServerSocket(9999);
            Socket  clientSocket=serverSocket.accept();


            BufferedReader reader=new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter writer=new PrintWriter(clientSocket.getOutputStream(),true);

            String message= reader.readLine();
            System.out.println(message);

            writer.println("已收到消息"+message);


            reader.close();
            writer.close();
            serverSocket.close();
            clientSocket.close();

        } catch (IOException e) {
            System.out.println("TCP服务器出错：" + e.getMessage());
        }
    }
}
