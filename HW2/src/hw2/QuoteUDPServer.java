package hw2;

import java.net.DatagramSocket;
import java.net.DatagramPacket;
import java.io.IOException;
import java.util.Random;

public class QuoteUDPServer {

    public static void main(String[] args) throws IOException {

        DatagramSocket socket = new DatagramSocket(8080);

        System.out.println("Server is listening on port 8080");

        String[] quotes = {
            "Never give up.",
            "Practice makes perfect.",
            "Knowledge is power.",
            "Believe in yourself.",
            "Every day is a new beginning."
        };

        Random random = new Random();

        while (true) {

            byte[] buffer = new byte[1024];

            DatagramPacket request =
                    new DatagramPacket(buffer, buffer.length);

            socket.receive(request);

            String message = new String(
                    request.getData(), 0, request.getLength());

            System.out.println("Received: " + message);

            if (message.equals("exit")) {
                break;
            }

            if (message.equals("GET")) {

                int index = random.nextInt(quotes.length);

                String quote = quotes[index];

                byte[] data = quote.getBytes();

                DatagramPacket response = new DatagramPacket(
                        data, data.length,
                        request.getAddress(),
                        request.getPort());

                socket.send(response);

                System.out.println("Sent: " + quote);
            }
        }

        socket.close();

        System.out.println("Server closed");
    }
}