package segment12;

import com.sun.security.ntlm.Server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

public class PortDemo {
    public static void main(String[] args) {
        new Thread(()->{
           try{
               ServerSocket serverSocket =new ServerSocket(8888);
               System.out.println("服务器启动，占用8888端口");

               //等待客户连接
               Socket clientsSocket =serverSocket.accept();
               System.out.println("客户端已连接"+ clientsSocket.getPort());

               serverSocket.close();
           } catch (IOException e) {
               throw new RuntimeException(e);
           }
        }).start();




        try {
            Thread.sleep(1000);
            Socket clientSocket=new Socket("localhost",8888);

            clientSocket.close();


        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
