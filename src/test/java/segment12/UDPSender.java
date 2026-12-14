package segment12;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class UDPSender {
    public static void main(String[] args) {
        try {
            // 创建UDP套接字（类似普通平邮的快递袋）
            DatagramSocket socket = new DatagramSocket();
            // 要发送的数据
            String message = "这是一个UDP测试消息";
            // 将数据打包成UDP数据包（类似把信件放入平邮袋）
            byte[] buffer = message.getBytes();
            InetAddress receiverAddress = InetAddress.getLocalHost();
            int port = 8888;
            DatagramPacket packet = new DatagramPacket(
                    buffer, buffer.length, receiverAddress, port);
            // 发送数据包（类似把平邮袋交给邮局）
            socket.send(packet);
            System.out.println("UDP消息已发送：" + message);
            // 关闭套接字
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
