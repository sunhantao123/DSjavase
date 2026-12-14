package segment12;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.*;

public class HTTPDemo {
    public static void main(String[] args) {
        try {
            //创建URL连接
            URL url = new URL("https://www.baidu.com");
            //建立http连接
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            //设置连接方式
            connection.setRequestMethod("GET");
            //获取响应码
            int responseCode = connection.getResponseCode();
            System.out.println("http响应码" + responseCode);

            if (responseCode == HttpURLConnection.HTTP_OK) {

                BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String line;
                StringBuilder response = new StringBuilder();
                while ((line = reader.readLine()) != null) {
                    response.append(line);

                }
                reader.close();

                System.out.println("百度首页部分内容：");
                // 只显示前500个字符
                System.out.println(response.substring(0, Math.min(500, response.length())) + "...");

            }


        } catch (ProtocolException e) {
            throw new RuntimeException(e);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}