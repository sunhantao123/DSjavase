package segment12;



import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TCPClient {
    public static void main(String[] args) {
        try {
            // 连接服务器（类似找到快递站点）
            Socket socket = new Socket("localhost", 9999);

            // 获取输入输出流
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

            // 发送消息（类似寄出快递包裹）
            String message = "你好，这是TCP测试消息";
            writer.println(message);
            System.out.println("已发送消息：" + message);

            // 接收服务器响应（类似收到快递回执）
            String response = reader.readLine();
            System.out.println("收到服务器响应：" + response);

            // 关闭连接
            reader.close();
            writer.close();
            socket.close();
        } catch (IOException e) {
            System.out.println("TCP客户端出错：" + e.getMessage());
        }
    }
}
