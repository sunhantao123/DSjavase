package segment12;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class UDPReceiver {
    public static void main(String[] args) {
        try {
            // 创建UDP套接字，绑定到8888端口（类似在8888信箱收平邮）
            DatagramSocket socket = new DatagramSocket(8888);
            // 准备接收数据包的缓冲区
            byte[] buffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            System.out.println("等待接收UDP消息...");
            // 接收数据包（类似从信箱取平邮袋）
            socket.receive(packet);
            // 解析收到的数据
            String message = new String(packet.getData(), 0, packet.getLength());
            System.out.println("收到UDP消息：" + message);
            // 关闭套接字
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
