package hw2;

import java.net.DatagramSocket;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.io.IOException;
import java.util.Scanner;

public class QuoteUDPClient {

    public static void main(String[] args) throws IOException {

        DatagramSocket socket = new DatagramSocket();

        InetAddress address = InetAddress.getByName("localhost");

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("Enter GET or exit:");

            String message = scanner.nextLine();

            if (!message.equals("GET") && !message.equals("exit")) {
                System.out.println("Invalid command");
                continue;
            }

            byte[] data = message.getBytes();

            DatagramPacket request = new DatagramPacket(
                    data, data.length, address, 8080);

            socket.send(request);

            if (message.equals("exit")) {
                break;
            }

            byte[] buffer = new byte[1024];

            DatagramPacket response =
                    new DatagramPacket(buffer, buffer.length);

            socket.receive(response);

            String quote = new String(
                    response.getData(), 0, response.getLength());

            System.out.println("Quote: " + quote);
        }

        scanner.close();
        socket.close();
    }
}